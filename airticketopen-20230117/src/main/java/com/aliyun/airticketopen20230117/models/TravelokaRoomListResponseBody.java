// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaRoomListResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaRoomListResponseBodyData data;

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

    public static TravelokaRoomListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaRoomListResponseBody self = new TravelokaRoomListResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaRoomListResponseBody setData(TravelokaRoomListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaRoomListResponseBodyData getData() {
        return this.data;
    }

    public TravelokaRoomListResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaRoomListResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaRoomListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaRoomListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaRoomListResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>2023-01-01T00:00:00.000Z</p>
         */
        @NameInMap("cancelDateTime")
        public String cancelDateTime;

        /**
         * <strong>example:</strong>
         * <p>50.00</p>
         */
        @NameInMap("cancellationFee")
        public Double cancellationFee;

        /**
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("currency")
        public String currency;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("nightCount")
        public Integer nightCount;

        public static TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList self = new TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList setCancelDateTime(String cancelDateTime) {
            this.cancelDateTime = cancelDateTime;
            return this;
        }
        public String getCancelDateTime() {
            return this.cancelDateTime;
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList setCancellationFee(Double cancellationFee) {
            this.cancellationFee = cancellationFee;
            return this;
        }
        public Double getCancellationFee() {
            return this.cancellationFee;
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList setNightCount(Integer nightCount) {
            this.nightCount = nightCount;
            return this;
        }
        public Integer getNightCount() {
            return this.nightCount;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicy extends TeaModel {
        @NameInMap("providerCancellationPolicyInfoList")
        public java.util.List<TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList;

        public static TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicy build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicy self = new TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicy();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicy setProviderCancellationPolicyInfoList(java.util.List<TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList) {
            this.providerCancellationPolicyInfoList = providerCancellationPolicyInfoList;
            return this;
        }
        public java.util.List<TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicyProviderCancellationPolicyInfoList> getProviderCancellationPolicyInfoList() {
            return this.providerCancellationPolicyInfoList;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsInventoriesMealPlanPax extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("adults")
        public Integer adults;

        public static TravelokaRoomListResponseBodyDataResultsInventoriesMealPlanPax build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsInventoriesMealPlanPax self = new TravelokaRoomListResponseBodyDataResultsInventoriesMealPlanPax();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesMealPlanPax setAdults(Integer adults) {
            this.adults = adults;
            return this;
        }
        public Integer getAdults() {
            return this.adults;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>BF</p>
         */
        @NameInMap("code")
        public String code;

        @NameInMap("pax")
        public TravelokaRoomListResponseBodyDataResultsInventoriesMealPlanPax pax;

        public static TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan self = new TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan setPax(TravelokaRoomListResponseBodyDataResultsInventoriesMealPlanPax pax) {
            this.pax = pax;
            return this;
        }
        public TravelokaRoomListResponseBodyDataResultsInventoriesMealPlanPax getPax() {
            return this.pax;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("currency")
        public String currency;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("fees")
        public Double fees;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("taxes")
        public Double taxes;

        /**
         * <strong>example:</strong>
         * <p>100.00</p>
         */
        @NameInMap("totalFare")
        public Double totalFare;

        public static TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate self = new TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsInventories extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>T1</p>
         */
        @NameInMap("availabilityToken")
        public String availabilityToken;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("breakfastIncluded")
        public Boolean breakfastIncluded;

        @NameInMap("cancellationPolicy")
        public TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicy cancellationPolicy;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("commissionRate")
        public Double commissionRate;

        /**
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("currency")
        public String currency;

        @NameInMap("mealPlan")
        public TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan mealPlan;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("numChargedRooms")
        public Integer numChargedRooms;

        @NameInMap("providerOriginalRate")
        public TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate providerOriginalRate;

        /**
         * <strong>example:</strong>
         * <p>PAY_NOW</p>
         */
        @NameInMap("rateType")
        public String rateType;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("refundable")
        public Boolean refundable;

        @NameInMap("wifiIncluded")
        public Boolean wifiIncluded;

        public static TravelokaRoomListResponseBodyDataResultsInventories build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsInventories self = new TravelokaRoomListResponseBodyDataResultsInventories();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setAvailabilityToken(String availabilityToken) {
            this.availabilityToken = availabilityToken;
            return this;
        }
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setBreakfastIncluded(Boolean breakfastIncluded) {
            this.breakfastIncluded = breakfastIncluded;
            return this;
        }
        public Boolean getBreakfastIncluded() {
            return this.breakfastIncluded;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setCancellationPolicy(TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicy cancellationPolicy) {
            this.cancellationPolicy = cancellationPolicy;
            return this;
        }
        public TravelokaRoomListResponseBodyDataResultsInventoriesCancellationPolicy getCancellationPolicy() {
            return this.cancellationPolicy;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setCommissionRate(Double commissionRate) {
            this.commissionRate = commissionRate;
            return this;
        }
        public Double getCommissionRate() {
            return this.commissionRate;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setMealPlan(TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan mealPlan) {
            this.mealPlan = mealPlan;
            return this;
        }
        public TravelokaRoomListResponseBodyDataResultsInventoriesMealPlan getMealPlan() {
            return this.mealPlan;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setNumChargedRooms(Integer numChargedRooms) {
            this.numChargedRooms = numChargedRooms;
            return this;
        }
        public Integer getNumChargedRooms() {
            return this.numChargedRooms;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setProviderOriginalRate(TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate providerOriginalRate) {
            this.providerOriginalRate = providerOriginalRate;
            return this;
        }
        public TravelokaRoomListResponseBodyDataResultsInventoriesProviderOriginalRate getProviderOriginalRate() {
            return this.providerOriginalRate;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setRateType(String rateType) {
            this.rateType = rateType;
            return this;
        }
        public String getRateType() {
            return this.rateType;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setRefundable(Boolean refundable) {
            this.refundable = refundable;
            return this;
        }
        public Boolean getRefundable() {
            return this.refundable;
        }

        public TravelokaRoomListResponseBodyDataResultsInventories setWifiIncluded(Boolean wifiIncluded) {
            this.wifiIncluded = wifiIncluded;
            return this;
        }
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsRoomBeds extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>KING</p>
         */
        @NameInMap("bedType")
        public String bedType;

        @NameInMap("description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("numBeds")
        public Integer numBeds;

        public static TravelokaRoomListResponseBodyDataResultsRoomBeds build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsRoomBeds self = new TravelokaRoomListResponseBodyDataResultsRoomBeds();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsRoomBeds setBedType(String bedType) {
            this.bedType = bedType;
            return this;
        }
        public String getBedType() {
            return this.bedType;
        }

        public TravelokaRoomListResponseBodyDataResultsRoomBeds setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public TravelokaRoomListResponseBodyDataResultsRoomBeds setNumBeds(Integer numBeds) {
            this.numBeds = numBeds;
            return this;
        }
        public Integer getNumBeds() {
            return this.numBeds;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("height")
        public Integer height;

        @NameInMap("url")
        public String url;

        /**
         * <strong>example:</strong>
         * <p>800</p>
         */
        @NameInMap("width")
        public Integer width;

        public static TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets self = new TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets setHeight(Integer height) {
            this.height = height;
            return this;
        }
        public Integer getHeight() {
            return this.height;
        }

        public TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

        public TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets setWidth(Integer width) {
            this.width = width;
            return this;
        }
        public Integer getWidth() {
            return this.width;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("maxChildOccupancy")
        public Integer maxChildOccupancy;

        /**
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("maxOccupancy")
        public Integer maxOccupancy;

        public static TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy self = new TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy setMaxChildOccupancy(Integer maxChildOccupancy) {
            this.maxChildOccupancy = maxChildOccupancy;
            return this;
        }
        public Integer getMaxChildOccupancy() {
            return this.maxChildOccupancy;
        }

        public TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy setMaxOccupancy(Integer maxOccupancy) {
            this.maxOccupancy = maxOccupancy;
            return this;
        }
        public Integer getMaxOccupancy() {
            return this.maxOccupancy;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsRoomSize extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("size")
        public Double size;

        /**
         * <strong>example:</strong>
         * <p>SQUARE_METER</p>
         */
        @NameInMap("unit")
        public String unit;

        public static TravelokaRoomListResponseBodyDataResultsRoomSize build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsRoomSize self = new TravelokaRoomListResponseBodyDataResultsRoomSize();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsRoomSize setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public TravelokaRoomListResponseBodyDataResultsRoomSize setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResultsRoom extends TeaModel {
        @NameInMap("beds")
        public java.util.List<TravelokaRoomListResponseBodyDataResultsRoomBeds> beds;

        /**
         * <strong>example:</strong>
         * <p>Deluxe King Room</p>
         */
        @NameInMap("caption")
        public String caption;

        @NameInMap("description")
        public String description;

        @NameInMap("embeddedAssets")
        public java.util.List<TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets> embeddedAssets;

        @NameInMap("hasTerrace")
        public Boolean hasTerrace;

        /**
         * <strong>example:</strong>
         * <p>DOUBLE</p>
         */
        @NameInMap("hotelRoomType")
        public String hotelRoomType;

        @NameInMap("occupancyPolicy")
        public TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy occupancyPolicy;

        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("providerHotelId")
        public String providerHotelId;

        /**
         * <strong>example:</strong>
         * <p>R001</p>
         */
        @NameInMap("providerHotelRoomId")
        public String providerHotelRoomId;

        @NameInMap("size")
        public TravelokaRoomListResponseBodyDataResultsRoomSize size;

        /**
         * <strong>example:</strong>
         * <p>NS</p>
         */
        @NameInMap("smokingPreferences")
        public String smokingPreferences;

        @NameInMap("view")
        public String view;

        public static TravelokaRoomListResponseBodyDataResultsRoom build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResultsRoom self = new TravelokaRoomListResponseBodyDataResultsRoom();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setBeds(java.util.List<TravelokaRoomListResponseBodyDataResultsRoomBeds> beds) {
            this.beds = beds;
            return this;
        }
        public java.util.List<TravelokaRoomListResponseBodyDataResultsRoomBeds> getBeds() {
            return this.beds;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setCaption(String caption) {
            this.caption = caption;
            return this;
        }
        public String getCaption() {
            return this.caption;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setEmbeddedAssets(java.util.List<TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets> embeddedAssets) {
            this.embeddedAssets = embeddedAssets;
            return this;
        }
        public java.util.List<TravelokaRoomListResponseBodyDataResultsRoomEmbeddedAssets> getEmbeddedAssets() {
            return this.embeddedAssets;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setHasTerrace(Boolean hasTerrace) {
            this.hasTerrace = hasTerrace;
            return this;
        }
        public Boolean getHasTerrace() {
            return this.hasTerrace;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setHotelRoomType(String hotelRoomType) {
            this.hotelRoomType = hotelRoomType;
            return this;
        }
        public String getHotelRoomType() {
            return this.hotelRoomType;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setOccupancyPolicy(TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy occupancyPolicy) {
            this.occupancyPolicy = occupancyPolicy;
            return this;
        }
        public TravelokaRoomListResponseBodyDataResultsRoomOccupancyPolicy getOccupancyPolicy() {
            return this.occupancyPolicy;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setProviderHotelId(String providerHotelId) {
            this.providerHotelId = providerHotelId;
            return this;
        }
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setProviderHotelRoomId(String providerHotelRoomId) {
            this.providerHotelRoomId = providerHotelRoomId;
            return this;
        }
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setSize(TravelokaRoomListResponseBodyDataResultsRoomSize size) {
            this.size = size;
            return this;
        }
        public TravelokaRoomListResponseBodyDataResultsRoomSize getSize() {
            return this.size;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setSmokingPreferences(String smokingPreferences) {
            this.smokingPreferences = smokingPreferences;
            return this;
        }
        public String getSmokingPreferences() {
            return this.smokingPreferences;
        }

        public TravelokaRoomListResponseBodyDataResultsRoom setView(String view) {
            this.view = view;
            return this;
        }
        public String getView() {
            return this.view;
        }

    }

    public static class TravelokaRoomListResponseBodyDataResults extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        @NameInMap("inventories")
        public java.util.List<TravelokaRoomListResponseBodyDataResultsInventories> inventories;

        @NameInMap("room")
        public TravelokaRoomListResponseBodyDataResultsRoom room;

        public static TravelokaRoomListResponseBodyDataResults build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyDataResults self = new TravelokaRoomListResponseBodyDataResults();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyDataResults setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaRoomListResponseBodyDataResults setInventories(java.util.List<TravelokaRoomListResponseBodyDataResultsInventories> inventories) {
            this.inventories = inventories;
            return this;
        }
        public java.util.List<TravelokaRoomListResponseBodyDataResultsInventories> getInventories() {
            return this.inventories;
        }

        public TravelokaRoomListResponseBodyDataResults setRoom(TravelokaRoomListResponseBodyDataResultsRoom room) {
            this.room = room;
            return this;
        }
        public TravelokaRoomListResponseBodyDataResultsRoom getRoom() {
            return this.room;
        }

    }

    public static class TravelokaRoomListResponseBodyData extends TeaModel {
        @NameInMap("results")
        public java.util.List<TravelokaRoomListResponseBodyDataResults> results;

        public static TravelokaRoomListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaRoomListResponseBodyData self = new TravelokaRoomListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaRoomListResponseBodyData setResults(java.util.List<TravelokaRoomListResponseBodyDataResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<TravelokaRoomListResponseBodyDataResults> getResults() {
            return this.results;
        }

    }

}
