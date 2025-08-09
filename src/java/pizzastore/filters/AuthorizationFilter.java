package pizzastore.filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import pizzastore.dto.response.BaseResponse;
import pizzastore.model.Account;
import pizzastore.model.Category;
import pizzastore.services.CategoriesService;
import pizzastore.utils.Const;

@WebFilter("/*")
public class AuthorizationFilter implements Filter {

    private CategoriesService categoriesService = new CategoriesService();

    private static final List<String> PUBLIC_URLS = Arrays.asList(
            Const.LOGIN_URL,
            Const.HOME_URL,
            Const.HOME_SEARCH_URL,
            Const.REGISTER_ACCOUNT_URL,
            Const.CATEGORY_URL,
            Const.IMAGE_URL
    );

    private static final List<String> USER_PROTECTED_URLS = Arrays.asList(
            Const.ADD_CART_URL,
            Const.VIEW_CART_URL,
            Const.EDIT_CART_URL,
            Const.REMOVE_CART_URL,
            Const.ORDER_PREVIEW_URL,
            Const.ORDER_SUBMIT_URL,
            Const.ORDER_VIEW_URL,
            Const.ORDER_EDIT_URL,
            Const.ORDER_VIEW_DETAIL_URL
    );

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String path = request.getRequestURI().substring(request.getContextPath().length());
        HttpSession session = request.getSession(false);
        Account account = (session != null) ? (Account) session.getAttribute("account") : null;

        boolean isLoggedIn = account != null;
        boolean isAdmin = isLoggedIn && account.getType() == 1;
        boolean isUser = isLoggedIn && account.getType() == 2;

        BaseResponse<List<Category>> baseResponse = categoriesService.getAllWithSale();
        if (baseResponse.isSuccess()) {
            request.setAttribute("categories", baseResponse.getData());
        }

        if (isPublicUrl(path)) {
            chain.doFilter(req, res);
            return;
        }
        
        if(isAdmin){
            chain.doFilter(req, res);
            return;
        }
        
        if (path.startsWith("/admin")) {
            if (!isLoggedIn) {
                response.sendRedirect(request.getContextPath() + Const.DENIED_LOGIN);
                return;
            } else if (!isAdmin) {
                response.sendRedirect(request.getContextPath() + Const.ERROR_ADMIN);
                return;
            } else {
                chain.doFilter(req, res);
                return;
            }
        }
        
        

        if (isUserProtectedUrl(path)) {
            if (!isUser) {
                response.sendRedirect(request.getContextPath() + Const.DENIED_LOGIN);
                return;
            } else {
                chain.doFilter(req, res);
                return;
            }
        }

        chain.doFilter(req, res);
    }

    private boolean isPublicUrl(String path) {
        return PUBLIC_URLS.stream().anyMatch(path::startsWith);
    }
    


    private boolean isUserProtectedUrl(String path) {
        return USER_PROTECTED_URLS.stream().anyMatch(path::startsWith);
    }

}
