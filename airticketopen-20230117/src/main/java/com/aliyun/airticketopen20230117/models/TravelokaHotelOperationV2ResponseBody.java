// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaHotelOperationV2ResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaHotelOperationV2ResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>CityCodeRequired</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>城市编码不能为空</p>
     */
    @NameInMap("ErrorMsg")
    public String errorMsg;

    /**
     * <strong>example:</strong>
     * <p>260E4F99-983D-1919-834C-5C42E98E5B2B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    @NameInMap("TracerId")
    public String tracerId;

    public static TravelokaHotelOperationV2ResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaHotelOperationV2ResponseBody self = new TravelokaHotelOperationV2ResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaHotelOperationV2ResponseBody setData(TravelokaHotelOperationV2ResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaHotelOperationV2ResponseBodyData getData() {
        return this.data;
    }

    public TravelokaHotelOperationV2ResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaHotelOperationV2ResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaHotelOperationV2ResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaHotelOperationV2ResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaHotelOperationV2ResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaHotelOperationV2ResponseBodyDataErrors extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("errorId")
        public String errorId;

        /**
         * <strong>example:</strong>
         * <p>酒店 NOT_EXIST 不存在或无静态数据</p>
         */
        @NameInMap("errorMessage")
        public String errorMessage;

        /**
         * <strong>example:</strong>
         * <p>NOT_FOUND</p>
         */
        @NameInMap("errorStatus")
        public String errorStatus;

        public static TravelokaHotelOperationV2ResponseBodyDataErrors build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataErrors self = new TravelokaHotelOperationV2ResponseBodyDataErrors();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataErrors setErrorId(String errorId) {
            this.errorId = errorId;
            return this;
        }
        public String getErrorId() {
            return this.errorId;
        }

        public TravelokaHotelOperationV2ResponseBodyDataErrors setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public TravelokaHotelOperationV2ResponseBodyDataErrors setErrorStatus(String errorStatus) {
            this.errorStatus = errorStatus;
            return this;
        }
        public String getErrorStatus() {
            return this.errorStatus;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>HOTEL</p>
         */
        @NameInMap("propertyType")
        public String propertyType;

        /**
         * <strong>example:</strong>
         * <p>4.5</p>
         */
        @NameInMap("starRating")
        public Double starRating;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization setPropertyType(String propertyType) {
            this.propertyType = propertyType;
            return this;
        }
        public String getPropertyType() {
            return this.propertyType;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization setStarRating(Double starRating) {
            this.starRating = starRating;
            return this;
        }
        public Double getStarRating() {
            return this.starRating;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>14:00</p>
         */
        @NameInMap("checkInTime")
        public String checkInTime;

        /**
         * <strong>example:</strong>
         * <p>12:00</p>
         */
        @NameInMap("checkOutTime")
        public String checkOutTime;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut setCheckInTime(String checkInTime) {
            this.checkInTime = checkInTime;
            return this;
        }
        public String getCheckInTime() {
            return this.checkInTime;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut setCheckOutTime(String checkOutTime) {
            this.checkOutTime = checkOutTime;
            return this;
        }
        public String getCheckOutTime() {
            return this.checkOutTime;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyDescription extends TeaModel {
        @NameInMap("general")
        public String general;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyDescription build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyDescription self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyDescription();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyDescription setGeneral(String general) {
            this.general = general;
            return this;
        }
        public String getGeneral() {
            return this.general;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilitiesFeeInfo extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isFree")
        public Boolean isFree;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilitiesFeeInfo build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilitiesFeeInfo self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilitiesFeeInfo();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilitiesFeeInfo setIsFree(Boolean isFree) {
            this.isFree = isFree;
            return this;
        }
        public Boolean getIsFree() {
            return this.isFree;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>WIFI_ACCESS</p>
         */
        @NameInMap("facilityType")
        public String facilityType;

        @NameInMap("feeInfo")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilitiesFeeInfo feeInfo;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities setFacilityType(String facilityType) {
            this.facilityType = facilityType;
            return this;
        }
        public String getFacilityType() {
            return this.facilityType;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities setFeeInfo(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilitiesFeeInfo feeInfo) {
            this.feeInfo = feeInfo;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilitiesFeeInfo getFeeInfo() {
            return this.feeInfo;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilities extends TeaModel {
        @NameInMap("facilities")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities> facilities;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilities build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilities self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilities();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilities setFacilities(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities> facilities) {
            this.facilities = facilities;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilitiesFacilities> getFacilities() {
            return this.facilities;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>PRIMARY_IMAGE</p>
         */
        @NameInMap("caption")
        public String caption;

        /**
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("height")
        public Integer height;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isActive")
        public Boolean isActive;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isMain")
        public Boolean isMain;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("sort")
        public Integer sort;

        /**
         * <strong>example:</strong>
         * <p><a href="https://img.alicdn.com/x.jpg">https://img.alicdn.com/x.jpg</a></p>
         */
        @NameInMap("url")
        public String url;

        /**
         * <strong>example:</strong>
         * <p>800</p>
         */
        @NameInMap("width")
        public Integer width;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages setCaption(String caption) {
            this.caption = caption;
            return this;
        }
        public String getCaption() {
            return this.caption;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages setHeight(Integer height) {
            this.height = height;
            return this;
        }
        public Integer getHeight() {
            return this.height;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages setIsActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }
        public Boolean getIsActive() {
            return this.isActive;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages setIsMain(Boolean isMain) {
            this.isMain = isMain;
            return this;
        }
        public Boolean getIsMain() {
            return this.isMain;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages setSort(Integer sort) {
            this.sort = sort;
            return this;
        }
        public Integer getSort() {
            return this.sort;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages setWidth(Integer width) {
            this.width = width;
            return this;
        }
        public Integer getWidth() {
            return this.width;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>Jakarta</p>
         */
        @NameInMap("city")
        public String city;

        /**
         * <strong>example:</strong>
         * <p>Indonesia</p>
         */
        @NameInMap("country")
        public String country;

        @NameInMap("line")
        public java.util.List<String> line;

        /**
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("postalCode")
        public String postalCode;

        /**
         * <strong>example:</strong>
         * <p>Jakarta</p>
         */
        @NameInMap("province")
        public String province;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress setCity(String city) {
            this.city = city;
            return this;
        }
        public String getCity() {
            return this.city;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress setCountry(String country) {
            this.country = country;
            return this;
        }
        public String getCountry() {
            return this.country;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress setLine(java.util.List<String> line) {
            this.line = line;
            return this;
        }
        public java.util.List<String> getLine() {
            return this.line;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress setPostalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
        }
        public String getPostalCode() {
            return this.postalCode;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress setProvince(String province) {
            this.province = province;
            return this;
        }
        public String getProvince() {
            return this.province;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>-6.2</p>
         */
        @NameInMap("latitude")
        public Double latitude;

        /**
         * <strong>example:</strong>
         * <p>106.8</p>
         */
        @NameInMap("longitude")
        public Double longitude;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation setLatitude(Double latitude) {
            this.latitude = latitude;
            return this;
        }
        public Double getLatitude() {
            return this.latitude;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation setLongitude(Double longitude) {
            this.longitude = longitude;
            return this;
        }
        public Double getLongitude() {
            return this.longitude;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation extends TeaModel {
        @NameInMap("address")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress address;

        /**
         * <strong>example:</strong>
         * <p>CN</p>
         */
        @NameInMap("countryIso")
        public String countryIso;

        @NameInMap("geoLocation")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation geoLocation;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation setAddress(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress address) {
            this.address = address;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationAddress getAddress() {
            return this.address;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation setCountryIso(String countryIso) {
            this.countryIso = countryIso;
            return this;
        }
        public String getCountryIso() {
            return this.countryIso;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation setGeoLocation(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation geoLocation) {
            this.geoLocation = geoLocation;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocationGeoLocation getGeoLocation() {
            return this.geoLocation;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>Hilton Old Name</p>
         */
        @NameInMap("formerName")
        public String formerName;

        /**
         * <strong>example:</strong>
         * <p>Hilton</p>
         */
        @NameInMap("name")
        public String name;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName setFormerName(String formerName) {
            this.formerName = formerName;
            return this;
        }
        public String getFormerName() {
            return this.formerName;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyPaymentMethod extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>[&quot;PAY_NOW&quot;]</p>
         */
        @NameInMap("rateTypes")
        public java.util.List<String> rateTypes;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyPaymentMethod build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyPaymentMethod self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyPaymentMethod();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyPaymentMethod setRateTypes(java.util.List<String> rateTypes) {
            this.rateTypes = rateTypes;
            return this;
        }
        public java.util.List<String> getRateTypes() {
            return this.rateTypes;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>2020</p>
         */
        @NameInMap("builtYear")
        public Integer builtYear;

        /**
         * <strong>example:</strong>
         * <p>2023</p>
         */
        @NameInMap("lastRenovatedYear")
        public Integer lastRenovatedYear;

        /**
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("numFloors")
        public Integer numFloors;

        /**
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("numRooms")
        public Integer numRooms;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics self = new TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics setBuiltYear(Integer builtYear) {
            this.builtYear = builtYear;
            return this;
        }
        public Integer getBuiltYear() {
            return this.builtYear;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics setLastRenovatedYear(Integer lastRenovatedYear) {
            this.lastRenovatedYear = lastRenovatedYear;
            return this;
        }
        public Integer getLastRenovatedYear() {
            return this.lastRenovatedYear;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics setNumFloors(Integer numFloors) {
            this.numFloors = numFloors;
            return this;
        }
        public Integer getNumFloors() {
            return this.numFloors;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics setNumRooms(Integer numRooms) {
            this.numRooms = numRooms;
            return this;
        }
        public Integer getNumRooms() {
            return this.numRooms;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsProperty extends TeaModel {
        @NameInMap("propertyCategorization")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization propertyCategorization;

        @NameInMap("propertyCheckInOut")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut propertyCheckInOut;

        @NameInMap("propertyDescription")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyDescription propertyDescription;

        @NameInMap("propertyFacilities")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilities propertyFacilities;

        @NameInMap("propertyImages")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages> propertyImages;

        @NameInMap("propertyLocation")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation propertyLocation;

        @NameInMap("propertyName")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName propertyName;

        @NameInMap("propertyPaymentMethod")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyPaymentMethod propertyPaymentMethod;

        @NameInMap("propertyStatistics")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics propertyStatistics;

        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("providerPropertyId")
        public String providerPropertyId;

        /**
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("status")
        public String status;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsProperty build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsProperty self = new TravelokaHotelOperationV2ResponseBodyDataHotelsProperty();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyCategorization(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization propertyCategorization) {
            this.propertyCategorization = propertyCategorization;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCategorization getPropertyCategorization() {
            return this.propertyCategorization;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyCheckInOut(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut propertyCheckInOut) {
            this.propertyCheckInOut = propertyCheckInOut;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyCheckInOut getPropertyCheckInOut() {
            return this.propertyCheckInOut;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyDescription(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyDescription propertyDescription) {
            this.propertyDescription = propertyDescription;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyDescription getPropertyDescription() {
            return this.propertyDescription;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyFacilities(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilities propertyFacilities) {
            this.propertyFacilities = propertyFacilities;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyFacilities getPropertyFacilities() {
            return this.propertyFacilities;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyImages(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages> propertyImages) {
            this.propertyImages = propertyImages;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyImages> getPropertyImages() {
            return this.propertyImages;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyLocation(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation propertyLocation) {
            this.propertyLocation = propertyLocation;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyLocation getPropertyLocation() {
            return this.propertyLocation;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyName(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName propertyName) {
            this.propertyName = propertyName;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyName getPropertyName() {
            return this.propertyName;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyPaymentMethod(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyPaymentMethod propertyPaymentMethod) {
            this.propertyPaymentMethod = propertyPaymentMethod;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyPaymentMethod getPropertyPaymentMethod() {
            return this.propertyPaymentMethod;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setPropertyStatistics(TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics propertyStatistics) {
            this.propertyStatistics = propertyStatistics;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsPropertyPropertyStatistics getPropertyStatistics() {
            return this.propertyStatistics;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setProviderPropertyId(String providerPropertyId) {
            this.providerPropertyId = providerPropertyId;
            return this;
        }
        public String getProviderPropertyId() {
            return this.providerPropertyId;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilitiesFeeInfo extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isFree")
        public Boolean isFree;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilitiesFeeInfo build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilitiesFeeInfo self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilitiesFeeInfo();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilitiesFeeInfo setIsFree(Boolean isFree) {
            this.isFree = isFree;
            return this;
        }
        public Boolean getIsFree() {
            return this.isFree;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>AIR_CONDITIONING</p>
         */
        @NameInMap("facilityType")
        public String facilityType;

        @NameInMap("feeInfo")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilitiesFeeInfo feeInfo;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities setFacilityType(String facilityType) {
            this.facilityType = facilityType;
            return this;
        }
        public String getFacilityType() {
            return this.facilityType;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities setFeeInfo(TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilitiesFeeInfo feeInfo) {
            this.feeInfo = feeInfo;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilitiesFeeInfo getFeeInfo() {
            return this.feeInfo;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>GUEST_ROOM</p>
         */
        @NameInMap("caption")
        public String caption;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isActive")
        public Boolean isActive;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isMain")
        public Boolean isMain;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("sort")
        public Integer sort;

        /**
         * <strong>example:</strong>
         * <p><a href="https://img.alicdn.com/r.jpg">https://img.alicdn.com/r.jpg</a></p>
         */
        @NameInMap("url")
        public String url;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages setCaption(String caption) {
            this.caption = caption;
            return this;
        }
        public String getCaption() {
            return this.caption;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages setIsActive(Boolean isActive) {
            this.isActive = isActive;
            return this;
        }
        public Boolean getIsActive() {
            return this.isActive;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages setIsMain(Boolean isMain) {
            this.isMain = isMain;
            return this;
        }
        public Boolean getIsMain() {
            return this.isMain;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages setSort(Integer sort) {
            this.sort = sort;
            return this;
        }
        public Integer getSort() {
            return this.sort;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>KING</p>
         */
        @NameInMap("bedType")
        public String bedType;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("numBeds")
        public Integer numBeds;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds setBedType(String bedType) {
            this.bedType = bedType;
            return this;
        }
        public String getBedType() {
            return this.bedType;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds setNumBeds(Integer numBeds) {
            this.numBeds = numBeds;
            return this;
        }
        public Integer getNumBeds() {
            return this.numBeds;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangements extends TeaModel {
        @NameInMap("beds")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds> beds;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangements build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangements self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangements();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangements setBeds(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds> beds) {
            this.beds = beds;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangementsBeds> getBeds() {
            return this.beds;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayouts extends TeaModel {
        @NameInMap("arrangements")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangements> arrangements;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayouts build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayouts self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayouts();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayouts setArrangements(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangements> arrangements) {
            this.arrangements = arrangements;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayoutsArrangements> getArrangements() {
            return this.arrangements;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("maxAdultOccupancy")
        public Integer maxAdultOccupancy;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("maxChildOccupancy")
        public Integer maxChildOccupancy;

        /**
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("maxOccupancy")
        public Integer maxOccupancy;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies setMaxAdultOccupancy(Integer maxAdultOccupancy) {
            this.maxAdultOccupancy = maxAdultOccupancy;
            return this;
        }
        public Integer getMaxAdultOccupancy() {
            return this.maxAdultOccupancy;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies setMaxChildOccupancy(Integer maxChildOccupancy) {
            this.maxChildOccupancy = maxChildOccupancy;
            return this;
        }
        public Integer getMaxChildOccupancy() {
            return this.maxChildOccupancy;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies setMaxOccupancy(Integer maxOccupancy) {
            this.maxOccupancy = maxOccupancy;
            return this;
        }
        public Integer getMaxOccupancy() {
            return this.maxOccupancy;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>22</p>
         */
        @NameInMap("size")
        public Double size;

        /**
         * <strong>example:</strong>
         * <p>SQUARE_METER</p>
         */
        @NameInMap("unitOfMeasurement")
        public String unitOfMeasurement;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize setUnitOfMeasurement(String unitOfMeasurement) {
            this.unitOfMeasurement = unitOfMeasurement;
            return this;
        }
        public String getUnitOfMeasurement() {
            return this.unitOfMeasurement;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("hasWindow")
        public Boolean hasWindow;

        @NameInMap("roomViews")
        public java.util.List<String> roomViews;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView setHasWindow(Boolean hasWindow) {
            this.hasWindow = hasWindow;
            return this;
        }
        public Boolean getHasWindow() {
            return this.hasWindow;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView setRoomViews(java.util.List<String> roomViews) {
            this.roomViews = roomViews;
            return this;
        }
        public java.util.List<String> getRoomViews() {
            return this.roomViews;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotelsRooms extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("providerPropertyId")
        public String providerPropertyId;

        /**
         * <strong>example:</strong>
         * <p>R001</p>
         */
        @NameInMap("providerRoomId")
        public String providerRoomId;

        @NameInMap("roomDescription")
        public String roomDescription;

        @NameInMap("roomFacilities")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities> roomFacilities;

        @NameInMap("roomImages")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages> roomImages;

        @NameInMap("roomLayouts")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayouts> roomLayouts;

        /**
         * <strong>example:</strong>
         * <p>Deluxe King</p>
         */
        @NameInMap("roomName")
        public String roomName;

        @NameInMap("roomOccupancies")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies roomOccupancies;

        @NameInMap("roomSize")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize roomSize;

        @NameInMap("roomView")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView roomView;

        /**
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("status")
        public String status;

        public static TravelokaHotelOperationV2ResponseBodyDataHotelsRooms build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotelsRooms self = new TravelokaHotelOperationV2ResponseBodyDataHotelsRooms();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setProviderPropertyId(String providerPropertyId) {
            this.providerPropertyId = providerPropertyId;
            return this;
        }
        public String getProviderPropertyId() {
            return this.providerPropertyId;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setProviderRoomId(String providerRoomId) {
            this.providerRoomId = providerRoomId;
            return this;
        }
        public String getProviderRoomId() {
            return this.providerRoomId;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setRoomDescription(String roomDescription) {
            this.roomDescription = roomDescription;
            return this;
        }
        public String getRoomDescription() {
            return this.roomDescription;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setRoomFacilities(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities> roomFacilities) {
            this.roomFacilities = roomFacilities;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomFacilities> getRoomFacilities() {
            return this.roomFacilities;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setRoomImages(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages> roomImages) {
            this.roomImages = roomImages;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomImages> getRoomImages() {
            return this.roomImages;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setRoomLayouts(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayouts> roomLayouts) {
            this.roomLayouts = roomLayouts;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomLayouts> getRoomLayouts() {
            return this.roomLayouts;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setRoomName(String roomName) {
            this.roomName = roomName;
            return this;
        }
        public String getRoomName() {
            return this.roomName;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setRoomOccupancies(TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies roomOccupancies) {
            this.roomOccupancies = roomOccupancies;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomOccupancies getRoomOccupancies() {
            return this.roomOccupancies;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setRoomSize(TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize roomSize) {
            this.roomSize = roomSize;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomSize getRoomSize() {
            return this.roomSize;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setRoomView(TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView roomView) {
            this.roomView = roomView;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsRoomsRoomView getRoomView() {
            return this.roomView;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotelsRooms setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyDataHotels extends TeaModel {
        @NameInMap("property")
        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty property;

        /**
         * <strong>example:</strong>
         * <p>FLIGGY_GLOBAL_HOTEL</p>
         */
        @NameInMap("providerId")
        public String providerId;

        @NameInMap("rooms")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRooms> rooms;

        public static TravelokaHotelOperationV2ResponseBodyDataHotels build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyDataHotels self = new TravelokaHotelOperationV2ResponseBodyDataHotels();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotels setProperty(TravelokaHotelOperationV2ResponseBodyDataHotelsProperty property) {
            this.property = property;
            return this;
        }
        public TravelokaHotelOperationV2ResponseBodyDataHotelsProperty getProperty() {
            return this.property;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotels setProviderId(String providerId) {
            this.providerId = providerId;
            return this;
        }
        public String getProviderId() {
            return this.providerId;
        }

        public TravelokaHotelOperationV2ResponseBodyDataHotels setRooms(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRooms> rooms) {
            this.rooms = rooms;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotelsRooms> getRooms() {
            return this.rooms;
        }

    }

    public static class TravelokaHotelOperationV2ResponseBodyData extends TeaModel {
        @NameInMap("errors")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataErrors> errors;

        @NameInMap("hotels")
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotels> hotels;

        public static TravelokaHotelOperationV2ResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelOperationV2ResponseBodyData self = new TravelokaHotelOperationV2ResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelOperationV2ResponseBodyData setErrors(java.util.List<TravelokaHotelOperationV2ResponseBodyDataErrors> errors) {
            this.errors = errors;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataErrors> getErrors() {
            return this.errors;
        }

        public TravelokaHotelOperationV2ResponseBodyData setHotels(java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotels> hotels) {
            this.hotels = hotels;
            return this;
        }
        public java.util.List<TravelokaHotelOperationV2ResponseBodyDataHotels> getHotels() {
            return this.hotels;
        }

    }

}
