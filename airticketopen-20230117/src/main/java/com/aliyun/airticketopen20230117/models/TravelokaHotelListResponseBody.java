// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaHotelListResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaHotelListResponseBodyData data;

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

    public static TravelokaHotelListResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaHotelListResponseBody self = new TravelokaHotelListResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaHotelListResponseBody setData(TravelokaHotelListResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaHotelListResponseBodyData getData() {
        return this.data;
    }

    public TravelokaHotelListResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaHotelListResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaHotelListResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaHotelListResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaHotelListResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate extends TeaModel {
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

        public static TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate self = new TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaHotelListResponseBodyDataResultsHotelInventory extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>USD</p>
         */
        @NameInMap("currency")
        public String currency;

        /**
         * <strong>example:</strong>
         * <p>Deluxe King Room</p>
         */
        @NameInMap("hotelRoomName")
        public String hotelRoomName;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("maxExtraBeds")
        public Integer maxExtraBeds;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("numChargedRooms")
        public Integer numChargedRooms;

        @NameInMap("providerOriginalRate")
        public TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate providerOriginalRate;

        public static TravelokaHotelListResponseBodyDataResultsHotelInventory build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelListResponseBodyDataResultsHotelInventory self = new TravelokaHotelListResponseBodyDataResultsHotelInventory();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelListResponseBodyDataResultsHotelInventory setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaHotelListResponseBodyDataResultsHotelInventory setHotelRoomName(String hotelRoomName) {
            this.hotelRoomName = hotelRoomName;
            return this;
        }
        public String getHotelRoomName() {
            return this.hotelRoomName;
        }

        public TravelokaHotelListResponseBodyDataResultsHotelInventory setMaxExtraBeds(Integer maxExtraBeds) {
            this.maxExtraBeds = maxExtraBeds;
            return this;
        }
        public Integer getMaxExtraBeds() {
            return this.maxExtraBeds;
        }

        public TravelokaHotelListResponseBodyDataResultsHotelInventory setNumChargedRooms(Integer numChargedRooms) {
            this.numChargedRooms = numChargedRooms;
            return this;
        }
        public Integer getNumChargedRooms() {
            return this.numChargedRooms;
        }

        public TravelokaHotelListResponseBodyDataResultsHotelInventory setProviderOriginalRate(TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate providerOriginalRate) {
            this.providerOriginalRate = providerOriginalRate;
            return this;
        }
        public TravelokaHotelListResponseBodyDataResultsHotelInventoryProviderOriginalRate getProviderOriginalRate() {
            return this.providerOriginalRate;
        }

    }

    public static class TravelokaHotelListResponseBodyDataResultsRoomsBeds extends TeaModel {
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

        public static TravelokaHotelListResponseBodyDataResultsRoomsBeds build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelListResponseBodyDataResultsRoomsBeds self = new TravelokaHotelListResponseBodyDataResultsRoomsBeds();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelListResponseBodyDataResultsRoomsBeds setBedType(String bedType) {
            this.bedType = bedType;
            return this;
        }
        public String getBedType() {
            return this.bedType;
        }

        public TravelokaHotelListResponseBodyDataResultsRoomsBeds setNumBeds(Integer numBeds) {
            this.numBeds = numBeds;
            return this;
        }
        public Integer getNumBeds() {
            return this.numBeds;
        }

    }

    public static class TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy extends TeaModel {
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

        public static TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy self = new TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy setMaxChildOccupancy(Integer maxChildOccupancy) {
            this.maxChildOccupancy = maxChildOccupancy;
            return this;
        }
        public Integer getMaxChildOccupancy() {
            return this.maxChildOccupancy;
        }

        public TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy setMaxOccupancy(Integer maxOccupancy) {
            this.maxOccupancy = maxOccupancy;
            return this;
        }
        public Integer getMaxOccupancy() {
            return this.maxOccupancy;
        }

    }

    public static class TravelokaHotelListResponseBodyDataResultsRooms extends TeaModel {
        @NameInMap("beds")
        public java.util.List<TravelokaHotelListResponseBodyDataResultsRoomsBeds> beds;

        @NameInMap("occupancyPolicy")
        public TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy occupancyPolicy;

        /**
         * <strong>example:</strong>
         * <p>R001</p>
         */
        @NameInMap("providerHotelRoomId")
        public String providerHotelRoomId;

        /**
         * <strong>example:</strong>
         * <p>PAY_NOW</p>
         */
        @NameInMap("rateType")
        public String rateType;

        public static TravelokaHotelListResponseBodyDataResultsRooms build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelListResponseBodyDataResultsRooms self = new TravelokaHotelListResponseBodyDataResultsRooms();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelListResponseBodyDataResultsRooms setBeds(java.util.List<TravelokaHotelListResponseBodyDataResultsRoomsBeds> beds) {
            this.beds = beds;
            return this;
        }
        public java.util.List<TravelokaHotelListResponseBodyDataResultsRoomsBeds> getBeds() {
            return this.beds;
        }

        public TravelokaHotelListResponseBodyDataResultsRooms setOccupancyPolicy(TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy occupancyPolicy) {
            this.occupancyPolicy = occupancyPolicy;
            return this;
        }
        public TravelokaHotelListResponseBodyDataResultsRoomsOccupancyPolicy getOccupancyPolicy() {
            return this.occupancyPolicy;
        }

        public TravelokaHotelListResponseBodyDataResultsRooms setProviderHotelRoomId(String providerHotelRoomId) {
            this.providerHotelRoomId = providerHotelRoomId;
            return this;
        }
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        public TravelokaHotelListResponseBodyDataResultsRooms setRateType(String rateType) {
            this.rateType = rateType;
            return this;
        }
        public String getRateType() {
            return this.rateType;
        }

    }

    public static class TravelokaHotelListResponseBodyDataResults extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        @NameInMap("hotelInventory")
        public TravelokaHotelListResponseBodyDataResultsHotelInventory hotelInventory;

        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("providerHotelId")
        public String providerHotelId;

        @NameInMap("rooms")
        public java.util.List<TravelokaHotelListResponseBodyDataResultsRooms> rooms;

        public static TravelokaHotelListResponseBodyDataResults build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelListResponseBodyDataResults self = new TravelokaHotelListResponseBodyDataResults();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelListResponseBodyDataResults setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaHotelListResponseBodyDataResults setHotelInventory(TravelokaHotelListResponseBodyDataResultsHotelInventory hotelInventory) {
            this.hotelInventory = hotelInventory;
            return this;
        }
        public TravelokaHotelListResponseBodyDataResultsHotelInventory getHotelInventory() {
            return this.hotelInventory;
        }

        public TravelokaHotelListResponseBodyDataResults setProviderHotelId(String providerHotelId) {
            this.providerHotelId = providerHotelId;
            return this;
        }
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        public TravelokaHotelListResponseBodyDataResults setRooms(java.util.List<TravelokaHotelListResponseBodyDataResultsRooms> rooms) {
            this.rooms = rooms;
            return this;
        }
        public java.util.List<TravelokaHotelListResponseBodyDataResultsRooms> getRooms() {
            return this.rooms;
        }

    }

    public static class TravelokaHotelListResponseBodyData extends TeaModel {
        @NameInMap("results")
        public java.util.List<TravelokaHotelListResponseBodyDataResults> results;

        public static TravelokaHotelListResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaHotelListResponseBodyData self = new TravelokaHotelListResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaHotelListResponseBodyData setResults(java.util.List<TravelokaHotelListResponseBodyDataResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<TravelokaHotelListResponseBodyDataResults> getResults() {
            return this.results;
        }

    }

}
