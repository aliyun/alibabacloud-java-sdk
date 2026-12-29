// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class DataResultsValue extends TeaModel {
    @NameInMap("room")
    public DataResultsValueRoom room;

    @NameInMap("inventories")
    public java.util.List<DataResultsValueInventories> inventories;

    @NameInMap("TracerId")
    public String tracerId;

    public static DataResultsValue build(java.util.Map<String, ?> map) throws Exception {
        DataResultsValue self = new DataResultsValue();
        return TeaModel.build(map, self);
    }

    public DataResultsValue setRoom(DataResultsValueRoom room) {
        this.room = room;
        return this;
    }
    public DataResultsValueRoom getRoom() {
        return this.room;
    }

    public DataResultsValue setInventories(java.util.List<DataResultsValueInventories> inventories) {
        this.inventories = inventories;
        return this;
    }
    public java.util.List<DataResultsValueInventories> getInventories() {
        return this.inventories;
    }

    public DataResultsValue setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class DataResultsValueRoomSize extends TeaModel {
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

        public static DataResultsValueRoomSize build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueRoomSize self = new DataResultsValueRoomSize();
            return TeaModel.build(map, self);
        }

        public DataResultsValueRoomSize setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public DataResultsValueRoomSize setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

    public static class DataResultsValueRoomBeds extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("numBeds")
        public Integer numBeds;

        /**
         * <strong>example:</strong>
         * <p>KING</p>
         */
        @NameInMap("bedType")
        public String bedType;

        @NameInMap("description")
        public String description;

        public static DataResultsValueRoomBeds build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueRoomBeds self = new DataResultsValueRoomBeds();
            return TeaModel.build(map, self);
        }

        public DataResultsValueRoomBeds setNumBeds(Integer numBeds) {
            this.numBeds = numBeds;
            return this;
        }
        public Integer getNumBeds() {
            return this.numBeds;
        }

        public DataResultsValueRoomBeds setBedType(String bedType) {
            this.bedType = bedType;
            return this;
        }
        public String getBedType() {
            return this.bedType;
        }

        public DataResultsValueRoomBeds setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

    }

    public static class DataResultsValueRoomOccupancyPolicy extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("maxOccupancy")
        public Integer maxOccupancy;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("maxChildOccupancy")
        public Integer maxChildOccupancy;

        public static DataResultsValueRoomOccupancyPolicy build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueRoomOccupancyPolicy self = new DataResultsValueRoomOccupancyPolicy();
            return TeaModel.build(map, self);
        }

        public DataResultsValueRoomOccupancyPolicy setMaxOccupancy(Integer maxOccupancy) {
            this.maxOccupancy = maxOccupancy;
            return this;
        }
        public Integer getMaxOccupancy() {
            return this.maxOccupancy;
        }

        public DataResultsValueRoomOccupancyPolicy setMaxChildOccupancy(Integer maxChildOccupancy) {
            this.maxChildOccupancy = maxChildOccupancy;
            return this;
        }
        public Integer getMaxChildOccupancy() {
            return this.maxChildOccupancy;
        }

    }

    public static class DataResultsValueRoomEmbeddedAssets extends TeaModel {
        @NameInMap("url")
        public String url;

        /**
         * <strong>example:</strong>
         * <p>800</p>
         */
        @NameInMap("width")
        public Integer width;

        /**
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("height")
        public Integer height;

        public static DataResultsValueRoomEmbeddedAssets build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueRoomEmbeddedAssets self = new DataResultsValueRoomEmbeddedAssets();
            return TeaModel.build(map, self);
        }

        public DataResultsValueRoomEmbeddedAssets setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

        public DataResultsValueRoomEmbeddedAssets setWidth(Integer width) {
            this.width = width;
            return this;
        }
        public Integer getWidth() {
            return this.width;
        }

        public DataResultsValueRoomEmbeddedAssets setHeight(Integer height) {
            this.height = height;
            return this;
        }
        public Integer getHeight() {
            return this.height;
        }

    }

    public static class DataResultsValueRoom extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>R001</p>
         */
        @NameInMap("providerHotelRoomId")
        public String providerHotelRoomId;

        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("providerHotelId")
        public String providerHotelId;

        /**
         * <strong>example:</strong>
         * <p>Deluxe King Room</p>
         */
        @NameInMap("caption")
        public String caption;

        @NameInMap("description")
        public String description;

        @NameInMap("size")
        public DataResultsValueRoomSize size;

        @NameInMap("beds")
        public java.util.List<DataResultsValueRoomBeds> beds;

        @NameInMap("occupancyPolicy")
        public DataResultsValueRoomOccupancyPolicy occupancyPolicy;

        /**
         * <strong>example:</strong>
         * <p>DOUBLE</p>
         */
        @NameInMap("hotelRoomType")
        public String hotelRoomType;

        @NameInMap("view")
        public String view;

        @NameInMap("hasTerrace")
        public Boolean hasTerrace;

        /**
         * <strong>example:</strong>
         * <p>NS</p>
         */
        @NameInMap("smokingPreferences")
        public String smokingPreferences;

        @NameInMap("embeddedAssets")
        public java.util.List<DataResultsValueRoomEmbeddedAssets> embeddedAssets;

        public static DataResultsValueRoom build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueRoom self = new DataResultsValueRoom();
            return TeaModel.build(map, self);
        }

        public DataResultsValueRoom setProviderHotelRoomId(String providerHotelRoomId) {
            this.providerHotelRoomId = providerHotelRoomId;
            return this;
        }
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        public DataResultsValueRoom setProviderHotelId(String providerHotelId) {
            this.providerHotelId = providerHotelId;
            return this;
        }
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        public DataResultsValueRoom setCaption(String caption) {
            this.caption = caption;
            return this;
        }
        public String getCaption() {
            return this.caption;
        }

        public DataResultsValueRoom setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DataResultsValueRoom setSize(DataResultsValueRoomSize size) {
            this.size = size;
            return this;
        }
        public DataResultsValueRoomSize getSize() {
            return this.size;
        }

        public DataResultsValueRoom setBeds(java.util.List<DataResultsValueRoomBeds> beds) {
            this.beds = beds;
            return this;
        }
        public java.util.List<DataResultsValueRoomBeds> getBeds() {
            return this.beds;
        }

        public DataResultsValueRoom setOccupancyPolicy(DataResultsValueRoomOccupancyPolicy occupancyPolicy) {
            this.occupancyPolicy = occupancyPolicy;
            return this;
        }
        public DataResultsValueRoomOccupancyPolicy getOccupancyPolicy() {
            return this.occupancyPolicy;
        }

        public DataResultsValueRoom setHotelRoomType(String hotelRoomType) {
            this.hotelRoomType = hotelRoomType;
            return this;
        }
        public String getHotelRoomType() {
            return this.hotelRoomType;
        }

        public DataResultsValueRoom setView(String view) {
            this.view = view;
            return this;
        }
        public String getView() {
            return this.view;
        }

        public DataResultsValueRoom setHasTerrace(Boolean hasTerrace) {
            this.hasTerrace = hasTerrace;
            return this;
        }
        public Boolean getHasTerrace() {
            return this.hasTerrace;
        }

        public DataResultsValueRoom setSmokingPreferences(String smokingPreferences) {
            this.smokingPreferences = smokingPreferences;
            return this;
        }
        public String getSmokingPreferences() {
            return this.smokingPreferences;
        }

        public DataResultsValueRoom setEmbeddedAssets(java.util.List<DataResultsValueRoomEmbeddedAssets> embeddedAssets) {
            this.embeddedAssets = embeddedAssets;
            return this;
        }
        public java.util.List<DataResultsValueRoomEmbeddedAssets> getEmbeddedAssets() {
            return this.embeddedAssets;
        }

    }

    public static class DataResultsValueInventoriesMealPlanPax extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("adults")
        public Integer adults;

        public static DataResultsValueInventoriesMealPlanPax build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueInventoriesMealPlanPax self = new DataResultsValueInventoriesMealPlanPax();
            return TeaModel.build(map, self);
        }

        public DataResultsValueInventoriesMealPlanPax setAdults(Integer adults) {
            this.adults = adults;
            return this;
        }
        public Integer getAdults() {
            return this.adults;
        }

    }

    public static class DataResultsValueInventoriesMealPlan extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>BF</p>
         */
        @NameInMap("code")
        public String code;

        @NameInMap("pax")
        public DataResultsValueInventoriesMealPlanPax pax;

        public static DataResultsValueInventoriesMealPlan build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueInventoriesMealPlan self = new DataResultsValueInventoriesMealPlan();
            return TeaModel.build(map, self);
        }

        public DataResultsValueInventoriesMealPlan setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public DataResultsValueInventoriesMealPlan setPax(DataResultsValueInventoriesMealPlanPax pax) {
            this.pax = pax;
            return this;
        }
        public DataResultsValueInventoriesMealPlanPax getPax() {
            return this.pax;
        }

    }

    public static class DataResultsValueInventoriesProviderOriginalRate extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("currency")
        public String currency;

        /**
         * <strong>example:</strong>
         * <p>100.00</p>
         */
        @NameInMap("totalFare")
        public Double totalFare;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("taxes")
        public Double taxes;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("fees")
        public Double fees;

        public static DataResultsValueInventoriesProviderOriginalRate build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueInventoriesProviderOriginalRate self = new DataResultsValueInventoriesProviderOriginalRate();
            return TeaModel.build(map, self);
        }

        public DataResultsValueInventoriesProviderOriginalRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public DataResultsValueInventoriesProviderOriginalRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

        public DataResultsValueInventoriesProviderOriginalRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public DataResultsValueInventoriesProviderOriginalRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

    }

    public static class DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList extends TeaModel {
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
         * <p>1</p>
         */
        @NameInMap("nightCount")
        public Integer nightCount;

        /**
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("currency")
        public String currency;

        public static DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList self = new DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList();
            return TeaModel.build(map, self);
        }

        public DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList setCancelDateTime(String cancelDateTime) {
            this.cancelDateTime = cancelDateTime;
            return this;
        }
        public String getCancelDateTime() {
            return this.cancelDateTime;
        }

        public DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList setCancellationFee(Double cancellationFee) {
            this.cancellationFee = cancellationFee;
            return this;
        }
        public Double getCancellationFee() {
            return this.cancellationFee;
        }

        public DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList setNightCount(Integer nightCount) {
            this.nightCount = nightCount;
            return this;
        }
        public Integer getNightCount() {
            return this.nightCount;
        }

        public DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

    }

    public static class DataResultsValueInventoriesCancellationPolicy extends TeaModel {
        @NameInMap("providerCancellationPolicyInfoList")
        public java.util.List<DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList;

        public static DataResultsValueInventoriesCancellationPolicy build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueInventoriesCancellationPolicy self = new DataResultsValueInventoriesCancellationPolicy();
            return TeaModel.build(map, self);
        }

        public DataResultsValueInventoriesCancellationPolicy setProviderCancellationPolicyInfoList(java.util.List<DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList) {
            this.providerCancellationPolicyInfoList = providerCancellationPolicyInfoList;
            return this;
        }
        public java.util.List<DataResultsValueInventoriesCancellationPolicyProviderCancellationPolicyInfoList> getProviderCancellationPolicyInfoList() {
            return this.providerCancellationPolicyInfoList;
        }

    }

    public static class DataResultsValueInventories extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>T1</p>
         */
        @NameInMap("availabilityToken")
        public String availabilityToken;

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
        @NameInMap("breakfastIncluded")
        public Boolean breakfastIncluded;

        @NameInMap("mealPlan")
        public DataResultsValueInventoriesMealPlan mealPlan;

        @NameInMap("wifiIncluded")
        public Boolean wifiIncluded;

        /**
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("currency")
        public String currency;

        @NameInMap("providerOriginalRate")
        public DataResultsValueInventoriesProviderOriginalRate providerOriginalRate;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("numChargedRooms")
        public Integer numChargedRooms;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("refundable")
        public Boolean refundable;

        @NameInMap("cancellationPolicy")
        public DataResultsValueInventoriesCancellationPolicy cancellationPolicy;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("commissionRate")
        public Double commissionRate;

        public static DataResultsValueInventories build(java.util.Map<String, ?> map) throws Exception {
            DataResultsValueInventories self = new DataResultsValueInventories();
            return TeaModel.build(map, self);
        }

        public DataResultsValueInventories setAvailabilityToken(String availabilityToken) {
            this.availabilityToken = availabilityToken;
            return this;
        }
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        public DataResultsValueInventories setRateType(String rateType) {
            this.rateType = rateType;
            return this;
        }
        public String getRateType() {
            return this.rateType;
        }

        public DataResultsValueInventories setBreakfastIncluded(Boolean breakfastIncluded) {
            this.breakfastIncluded = breakfastIncluded;
            return this;
        }
        public Boolean getBreakfastIncluded() {
            return this.breakfastIncluded;
        }

        public DataResultsValueInventories setMealPlan(DataResultsValueInventoriesMealPlan mealPlan) {
            this.mealPlan = mealPlan;
            return this;
        }
        public DataResultsValueInventoriesMealPlan getMealPlan() {
            return this.mealPlan;
        }

        public DataResultsValueInventories setWifiIncluded(Boolean wifiIncluded) {
            this.wifiIncluded = wifiIncluded;
            return this;
        }
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

        public DataResultsValueInventories setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public DataResultsValueInventories setProviderOriginalRate(DataResultsValueInventoriesProviderOriginalRate providerOriginalRate) {
            this.providerOriginalRate = providerOriginalRate;
            return this;
        }
        public DataResultsValueInventoriesProviderOriginalRate getProviderOriginalRate() {
            return this.providerOriginalRate;
        }

        public DataResultsValueInventories setNumChargedRooms(Integer numChargedRooms) {
            this.numChargedRooms = numChargedRooms;
            return this;
        }
        public Integer getNumChargedRooms() {
            return this.numChargedRooms;
        }

        public DataResultsValueInventories setRefundable(Boolean refundable) {
            this.refundable = refundable;
            return this;
        }
        public Boolean getRefundable() {
            return this.refundable;
        }

        public DataResultsValueInventories setCancellationPolicy(DataResultsValueInventoriesCancellationPolicy cancellationPolicy) {
            this.cancellationPolicy = cancellationPolicy;
            return this;
        }
        public DataResultsValueInventoriesCancellationPolicy getCancellationPolicy() {
            return this.cancellationPolicy;
        }

        public DataResultsValueInventories setCommissionRate(Double commissionRate) {
            this.commissionRate = commissionRate;
            return this;
        }
        public Double getCommissionRate() {
            return this.commissionRate;
        }

    }

}
