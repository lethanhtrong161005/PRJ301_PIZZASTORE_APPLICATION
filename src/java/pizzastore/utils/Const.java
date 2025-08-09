package pizzastore.utils;

public interface Const {

    // PATH
    public static final String PATH_URL = "/images/";
    public static final String IMAGE_UPLOAD_DIR = "D:\\AS_PRJ\\PRJ301_PIZZASTORE_APPLICATION\\PRJ301_PIZZASTORE_APPLICATION\\images";
    public static final String IMAGE_URL = "/images/*";

    // WEB URL
    public static final String LOGIN_URL = "/auth/login";
    public static final String LOGOUT_URL = "/auth/logout";
    
    public static final String HOME_URL = "/home";
    public static final String HOME_SEARCH_URL = "/home/search";

    public static final String ADMIN_URL = "/admin/products";
    public static final String PRODUCT_DETAIL_URL = "/admin/product/detail";
    public static final String DELETE_PRODUCT_URL = "/admin/product/delete";
    public static final String CREATE_PRODUCT_URL = "/admin/product/create";
    public static final String EDIT_PRODUCT_URL = "/admin/product/edit";

    public static final String ADMIN_CATEGORY_URL = "/admin/category";
    public static final String ADD_CATEGORY_URL = "/admin/category/add";
    public static final String EDIT_CATEGORY_URL = "/admin/category/edit";
    public static final String DELETE_CATEGORY_URL = "/admin/category/delete";
    
    public static final String ADMIN_SUPPLIER_URL = "/admin/supplier";
    public static final String ADD_SUPPLIER_URL = "/admin/supplier/add";
    public static final String EDIT_SUPPLIER_URL = "/admin/supplier/edit";
    public static final String DELETE_SUPPLIER_URL = "/admin/supplier/delete";
    
    public static final String MANAGER_ORDER_URL = "/admin/order/manager";
    public static final String ADMIN_UPDATE_ORDER = "/admin/order/edit";
    public static final String ADMIN_SEARCH_ORDER = "/admin/order/search";
    
    public static final String ADMIN_VIEW_ORDER_DETAIL_URL = "/admin/order/detail/view";
    public static final String ADMIN_EDIT_ORDER_DETAIL_URL = "/admin/order/detail/view/edit";
    
    public static final String ADMIN_SALE_REPORT_URL = "/admin/report/view";
    
    public static final String CATEGORY_URL = "/category";
    
    public static final String ADD_CART_URL = "/cart/add";
    public static final String VIEW_CART_URL = "/cart/view";
    public static final String EDIT_CART_URL = "/cart/edit";
    public static final String REMOVE_CART_URL = "/cart/remove";
    
    public static final String ORDER_PREVIEW_URL = "/order/preview";
    public static final String ORDER_SUBMIT_URL = "/order/add";
    public static final String ORDER_VIEW_URL = "/order/view";
    public static final String ORDER_EDIT_URL = "/order/edit";
    public static final String ORDER_VIEW_DETAIL_URL = "/order/view/detail";
    
    public static final String REGISTER_ACCOUNT_URL = "/account/register";

    // PAGE
    public static final String HOME_PAGE = "/home.jsp";
    public static final String LOGIN_PAGE = "/login.jsp";
    public static final String ADMIN_PAGE = "/admin.jsp";
    public static final String PRODUCT_DETAIL_PAGE = "/pizza-detail.jsp";
    public static final String CONFIRM_DELETE_PAGE = "/confirm-delete.jsp";
    public static final String CREATE_PRODUCT_PAGE = "/create-pizza.jsp";
    public static final String EDIT_PRODUCT_PAGE = "/edit-pizza.jsp";
    public static final String ADMIN_CATEGORY_PAGE = "/admin-categories.jsp";
    public static final String ADMIN_SUPPLIER_PAGE = "/admin-suppliers.jsp";
    public static final String CART_PAGE = "/cart.jsp";
    public static final String REGISTER_PAGE = "/register.jsp";
    public static final String ORDER_PREVIEW_PAGE = "/orderpreview.jsp";
    public static final String MANAGER_ORDER_PAGE = "/admin-manager-order.jsp";
    public static final String ADMIN_ORDER_DETAIL_PAGE = "/admin-manager-order-detail.jsp";
    public static final String ORDER_VIEW_PAGE = "/user-order.jsp";
    public static final String ORDER_VIEW_DETAIL_PAGE = "/user-order-details.jsp";
    
    public static final String SALES_REPORT_PAGE = "/sale-report.jsp";
    public static final String CATEGORY_PAGE = "/category-user.jsp";
    
    public static final String TEMPLATES_EMAIL_PATH = "/templates/welcome-email.html";
    public static final String TEMPLATES_CREATE_ORDER_EMAIL_PATH = "/templates/order-confirmation.html";
    public static final String TEMPLATES_SHIPPED_ORDER_EMAIL_PATH = "/templates/order_shipped_template.html";
    
    
    public static final String DENIED_LOGIN = "/denied-login.jsp";
    public static final String ERROR_ADMIN = "/error-admin.jsp";
}
