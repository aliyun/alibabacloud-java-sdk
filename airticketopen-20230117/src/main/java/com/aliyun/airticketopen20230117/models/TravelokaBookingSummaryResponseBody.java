// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBookingSummaryResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaBookingSummaryResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>CreateOrderFailed</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <strong>example:</strong>
     * <p>创建订单失败</p>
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

    public static TravelokaBookingSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBookingSummaryResponseBody self = new TravelokaBookingSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaBookingSummaryResponseBody setData(TravelokaBookingSummaryResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaBookingSummaryResponseBodyData getData() {
        return this.data;
    }

    public TravelokaBookingSummaryResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaBookingSummaryResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaBookingSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaBookingSummaryResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaBookingSummaryResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaBookingSummaryResponseBodyDataGuests extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        /**
         * <strong>example:</strong>
         * <p>Jane</p>
         */
        @NameInMap("firstName")
        public String firstName;

        /**
         * <strong>example:</strong>
         * <p>Doe</p>
         */
        @NameInMap("lastName")
        public String lastName;

        /**
         * <strong>example:</strong>
         * <p>MR</p>
         */
        @NameInMap("title")
        public String title;

        public static TravelokaBookingSummaryResponseBodyDataGuests build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyDataGuests self = new TravelokaBookingSummaryResponseBodyDataGuests();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyDataGuests setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookingSummaryResponseBodyDataGuests setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public String getFirstName() {
            return this.firstName;
        }

        public TravelokaBookingSummaryResponseBodyDataGuests setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public String getLastName() {
            return this.lastName;
        }

        public TravelokaBookingSummaryResponseBodyDataGuests setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        /**
         * <strong>example:</strong>
         * <p>2026-10-28T00:00:00.000Z</p>
         */
        @NameInMap("cancelDateTime")
        public String cancelDateTime;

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

        public static TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList self = new TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList setCancelDateTime(String cancelDateTime) {
            this.cancelDateTime = cancelDateTime;
            return this;
        }
        public String getCancelDateTime() {
            return this.cancelDateTime;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList setCancellationFee(Double cancellationFee) {
            this.cancellationFee = cancellationFee;
            return this;
        }
        public Double getCancellationFee() {
            return this.cancellationFee;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList setNightCount(Integer nightCount) {
            this.nightCount = nightCount;
            return this;
        }
        public Integer getNightCount() {
            return this.nightCount;
        }

    }

    public static class TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        @NameInMap("providerCancellationPolicyInfoList")
        public java.util.List<TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList;

        public static TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy self = new TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy setProviderCancellationPolicyInfoList(java.util.List<TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList> providerCancellationPolicyInfoList) {
            this.providerCancellationPolicyInfoList = providerCancellationPolicyInfoList;
            return this;
        }
        public java.util.List<TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicyProviderCancellationPolicyInfoList> getProviderCancellationPolicyInfoList() {
            return this.providerCancellationPolicyInfoList;
        }

    }

    public static class TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlanPax extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("adults")
        public Integer adults;

        public static TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlanPax build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlanPax self = new TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlanPax();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlanPax setAdults(Integer adults) {
            this.adults = adults;
            return this;
        }
        public Integer getAdults() {
            return this.adults;
        }

    }

    public static class TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>BF</p>
         */
        @NameInMap("code")
        public String code;

        @NameInMap("pax")
        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlanPax pax;

        public static TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan self = new TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan setPax(TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlanPax pax) {
            this.pax = pax;
            return this;
        }
        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlanPax getPax() {
            return this.pax;
        }

    }

    public static class TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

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

        @NameInMap("taxes")
        public Double taxes;

        /**
         * <strong>example:</strong>
         * <p>574</p>
         */
        @NameInMap("totalFare")
        public Double totalFare;

        public static TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate self = new TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList extends TeaModel {
        @NameInMap("availabilityToken")
        public String availabilityToken;

        @NameInMap("cancellationPolicy")
        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy cancellationPolicy;

        @NameInMap("mealPlan")
        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan mealPlan;

        /**
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("numAdults")
        public Integer numAdults;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("numChildren")
        public Integer numChildren;

        /**
         * <strong>example:</strong>
         * <p>R001</p>
         */
        @NameInMap("providerHotelRoomId")
        public String providerHotelRoomId;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("refundable")
        public Boolean refundable;

        @NameInMap("roomBookingId")
        public String roomBookingId;

        @NameInMap("sellingRate")
        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate sellingRate;

        /**
         * <strong>example:</strong>
         * <p>ISSUED</p>
         */
        @NameInMap("status")
        public String status;

        public static TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList self = new TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setAvailabilityToken(String availabilityToken) {
            this.availabilityToken = availabilityToken;
            return this;
        }
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setCancellationPolicy(TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy cancellationPolicy) {
            this.cancellationPolicy = cancellationPolicy;
            return this;
        }
        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListCancellationPolicy getCancellationPolicy() {
            return this.cancellationPolicy;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setMealPlan(TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan mealPlan) {
            this.mealPlan = mealPlan;
            return this;
        }
        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListMealPlan getMealPlan() {
            return this.mealPlan;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setNumAdults(Integer numAdults) {
            this.numAdults = numAdults;
            return this;
        }
        public Integer getNumAdults() {
            return this.numAdults;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setNumChildren(Integer numChildren) {
            this.numChildren = numChildren;
            return this;
        }
        public Integer getNumChildren() {
            return this.numChildren;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setProviderHotelRoomId(String providerHotelRoomId) {
            this.providerHotelRoomId = providerHotelRoomId;
            return this;
        }
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setRefundable(Boolean refundable) {
            this.refundable = refundable;
            return this;
        }
        public Boolean getRefundable() {
            return this.refundable;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setRoomBookingId(String roomBookingId) {
            this.roomBookingId = roomBookingId;
            return this;
        }
        public String getRoomBookingId() {
            return this.roomBookingId;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setSellingRate(TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate sellingRate) {
            this.sellingRate = sellingRate;
            return this;
        }
        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryListSellingRate getSellingRate() {
            return this.sellingRate;
        }

        public TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class TravelokaBookingSummaryResponseBodyDataTotalRate extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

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

        @NameInMap("taxes")
        public Double taxes;

        /**
         * <strong>example:</strong>
         * <p>574</p>
         */
        @NameInMap("totalFare")
        public Double totalFare;

        public static TravelokaBookingSummaryResponseBodyDataTotalRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyDataTotalRate self = new TravelokaBookingSummaryResponseBodyDataTotalRate();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyDataTotalRate setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookingSummaryResponseBodyDataTotalRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaBookingSummaryResponseBodyDataTotalRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaBookingSummaryResponseBodyDataTotalRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaBookingSummaryResponseBodyDataTotalRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaBookingSummaryResponseBodyData extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        /**
         * <strong>example:</strong>
         * <p>BT1</p>
         */
        @NameInMap("bookingToken")
        public String bookingToken;

        @NameInMap("guests")
        public java.util.List<TravelokaBookingSummaryResponseBodyDataGuests> guests;

        /**
         * <strong>example:</strong>
         * <p>ON123456</p>
         */
        @NameInMap("issuanceId")
        public String issuanceId;

        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("providerHotelId")
        public String providerHotelId;

        @NameInMap("providerRoomBookingSummaryList")
        public java.util.List<TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList> providerRoomBookingSummaryList;

        /**
         * <strong>example:</strong>
         * <p>ISSUED</p>
         */
        @NameInMap("status")
        public String status;

        @NameInMap("totalRate")
        public TravelokaBookingSummaryResponseBodyDataTotalRate totalRate;

        /**
         * <strong>example:</strong>
         * <p>U1</p>
         */
        @NameInMap("uniqueId")
        public String uniqueId;

        public static TravelokaBookingSummaryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookingSummaryResponseBodyData self = new TravelokaBookingSummaryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaBookingSummaryResponseBodyData setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookingSummaryResponseBodyData setBookingToken(String bookingToken) {
            this.bookingToken = bookingToken;
            return this;
        }
        public String getBookingToken() {
            return this.bookingToken;
        }

        public TravelokaBookingSummaryResponseBodyData setGuests(java.util.List<TravelokaBookingSummaryResponseBodyDataGuests> guests) {
            this.guests = guests;
            return this;
        }
        public java.util.List<TravelokaBookingSummaryResponseBodyDataGuests> getGuests() {
            return this.guests;
        }

        public TravelokaBookingSummaryResponseBodyData setIssuanceId(String issuanceId) {
            this.issuanceId = issuanceId;
            return this;
        }
        public String getIssuanceId() {
            return this.issuanceId;
        }

        public TravelokaBookingSummaryResponseBodyData setProviderHotelId(String providerHotelId) {
            this.providerHotelId = providerHotelId;
            return this;
        }
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        public TravelokaBookingSummaryResponseBodyData setProviderRoomBookingSummaryList(java.util.List<TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList> providerRoomBookingSummaryList) {
            this.providerRoomBookingSummaryList = providerRoomBookingSummaryList;
            return this;
        }
        public java.util.List<TravelokaBookingSummaryResponseBodyDataProviderRoomBookingSummaryList> getProviderRoomBookingSummaryList() {
            return this.providerRoomBookingSummaryList;
        }

        public TravelokaBookingSummaryResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public TravelokaBookingSummaryResponseBodyData setTotalRate(TravelokaBookingSummaryResponseBodyDataTotalRate totalRate) {
            this.totalRate = totalRate;
            return this;
        }
        public TravelokaBookingSummaryResponseBodyDataTotalRate getTotalRate() {
            return this.totalRate;
        }

        public TravelokaBookingSummaryResponseBodyData setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
            return this;
        }
        public String getUniqueId() {
            return this.uniqueId;
        }

    }

}
