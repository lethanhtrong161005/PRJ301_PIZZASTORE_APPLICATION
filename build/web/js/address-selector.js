

let provincesCache = [];

async function initAddressSelector({
    provinceId = "province",
    districtId = "district",
    wardId = "ward",
    outputId = "fullAddress"
} = {}) {
    const provinceEl = document.getElementById(provinceId);
    const districtEl = document.getElementById(districtId);
    const wardEl = document.getElementById(wardId);
    const outputEl = document.getElementById(outputId);

    if (!provinceEl || !districtEl || !wardEl) {
        console.error("initAddressSelector: One or more elements are missing.");
        return;
    }


    if (provincesCache.length === 0) {
        try {
            const response = await fetch("https://provinces.open-api.vn/api/?depth=3");
            provincesCache = await response.json();
        } catch (error) {
            console.error("Failed to fetch province data:", error);
            return;
        }
    }


    provinceEl.innerHTML = `<option value="">Select Province</option>`;
    provincesCache.forEach(province =>
        provinceEl.add(new Option(province.name, province.code))
    );

    // When province changes
    provinceEl.addEventListener("change", () => {
        const selectedProvinceCode = provinceEl.value;
        const selectedProvince = provincesCache.find(p => p.code.toString() === selectedProvinceCode);

        districtEl.innerHTML = `<option value="">Select District</option>`;
        wardEl.innerHTML = `<option value="">Select Ward</option>`;

        if (!selectedProvince) return;

        selectedProvince.districts.forEach(district =>
            districtEl.add(new Option(district.name, district.code))
        );
        updateFullAddress();
    });


    districtEl.addEventListener("change", () => {
        const selectedProvinceCode = provinceEl.value;
        const selectedDistrictCode = districtEl.value;

        const selectedProvince = provincesCache.find(p => p.code.toString() === selectedProvinceCode);
        const selectedDistrict = selectedProvince?.districts.find(d => d.code.toString() === selectedDistrictCode);

        wardEl.innerHTML = `<option value="">Select Ward</option>`;
        if (!selectedDistrict) return;

        selectedDistrict.wards.forEach(ward =>
            wardEl.add(new Option(ward.name, ward.code))
        );
        updateFullAddress();
    });

    // When ward changes
    wardEl.addEventListener("change", updateFullAddress);

    function updateFullAddress() {
        if (!outputEl) return;

        const provinceName = provinceEl.options[provinceEl.selectedIndex]?.text || "";
        const districtName = districtEl.options[districtEl.selectedIndex]?.text || "";
        const wardName = wardEl.options[wardEl.selectedIndex]?.text || "";

        outputEl.value = (wardName && districtName && provinceName)
            ? `${wardName}, ${districtName}, ${provinceName}`
            : "";
    }
}

function updateFullAddress() {
    const province = document.getElementById("province").value;
    const district = document.getElementById("district").value;
    const ward = document.getElementById("ward").value;

    if (province && district && ward) {
        document.getElementById("newFullAddress").value = `${ward}, ${district}, ${province}`;
    }
}
