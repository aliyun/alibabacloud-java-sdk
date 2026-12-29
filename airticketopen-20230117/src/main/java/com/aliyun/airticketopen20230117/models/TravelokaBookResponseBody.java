// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBookResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaBookResponseBodyData data;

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

    public static TravelokaBookResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBookResponseBody self = new TravelokaBookResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaBookResponseBody setData(TravelokaBookResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaBookResponseBodyData getData() {
        return this.data;
    }

    public TravelokaBookResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaBookResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaBookResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaBookResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaBookResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaBookResponseBodyDataBookSpecContact extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        /**
         * <strong>example:</strong>
         * <p><a href="mailto:john@example.com">john@example.com</a></p>
         */
        @NameInMap("email")
        public String email;

        /**
         * <strong>example:</strong>
         * <p>John</p>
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
        @NameInMap("personTitle")
        public String personTitle;

        /**
         * <strong>example:</strong>
         * <p>[&quot;+628123456789&quot;]</p>
         */
        @NameInMap("phone")
        public java.util.List<String> phone;

        public static TravelokaBookResponseBodyDataBookSpecContact build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookResponseBodyDataBookSpecContact self = new TravelokaBookResponseBodyDataBookSpecContact();
            return TeaModel.build(map, self);
        }

        public TravelokaBookResponseBodyDataBookSpecContact setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookResponseBodyDataBookSpecContact setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public TravelokaBookResponseBodyDataBookSpecContact setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public String getFirstName() {
            return this.firstName;
        }

        public TravelokaBookResponseBodyDataBookSpecContact setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public String getLastName() {
            return this.lastName;
        }

        public TravelokaBookResponseBodyDataBookSpecContact setPersonTitle(String personTitle) {
            this.personTitle = personTitle;
            return this;
        }
        public String getPersonTitle() {
            return this.personTitle;
        }

        public TravelokaBookResponseBodyDataBookSpecContact setPhone(java.util.List<String> phone) {
            this.phone = phone;
            return this;
        }
        public java.util.List<String> getPhone() {
            return this.phone;
        }

    }

    public static class TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate extends TeaModel {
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

        public static TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate self = new TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate();
            return TeaModel.build(map, self);
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaBookResponseBodyDataBookSpecRoomSpecs extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        /**
         * <strong>example:</strong>
         * <p>4b1c2b99-be21-4a08-882a-e8b01a944af8</p>
         */
        @NameInMap("availabilityToken")
        public String availabilityToken;

        /**
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("breakfastIncluded")
        public Boolean breakfastIncluded;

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

        @NameInMap("sellingRate")
        public TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate sellingRate;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("wifiIncluded")
        public Boolean wifiIncluded;

        public static TravelokaBookResponseBodyDataBookSpecRoomSpecs build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookResponseBodyDataBookSpecRoomSpecs self = new TravelokaBookResponseBodyDataBookSpecRoomSpecs();
            return TeaModel.build(map, self);
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecs setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecs setAvailabilityToken(String availabilityToken) {
            this.availabilityToken = availabilityToken;
            return this;
        }
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecs setBreakfastIncluded(Boolean breakfastIncluded) {
            this.breakfastIncluded = breakfastIncluded;
            return this;
        }
        public Boolean getBreakfastIncluded() {
            return this.breakfastIncluded;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecs setProviderHotelRoomId(String providerHotelRoomId) {
            this.providerHotelRoomId = providerHotelRoomId;
            return this;
        }
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecs setRefundable(Boolean refundable) {
            this.refundable = refundable;
            return this;
        }
        public Boolean getRefundable() {
            return this.refundable;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecs setSellingRate(TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate sellingRate) {
            this.sellingRate = sellingRate;
            return this;
        }
        public TravelokaBookResponseBodyDataBookSpecRoomSpecsSellingRate getSellingRate() {
            return this.sellingRate;
        }

        public TravelokaBookResponseBodyDataBookSpecRoomSpecs setWifiIncluded(Boolean wifiIncluded) {
            this.wifiIncluded = wifiIncluded;
            return this;
        }
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

    }

    public static class TravelokaBookResponseBodyDataBookSpecSellingRate extends TeaModel {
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

        public static TravelokaBookResponseBodyDataBookSpecSellingRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookResponseBodyDataBookSpecSellingRate self = new TravelokaBookResponseBodyDataBookSpecSellingRate();
            return TeaModel.build(map, self);
        }

        public TravelokaBookResponseBodyDataBookSpecSellingRate setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookResponseBodyDataBookSpecSellingRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaBookResponseBodyDataBookSpecSellingRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaBookResponseBodyDataBookSpecSellingRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaBookResponseBodyDataBookSpecSellingRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaBookResponseBodyDataBookSpecTotalSearchRate extends TeaModel {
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

        public static TravelokaBookResponseBodyDataBookSpecTotalSearchRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookResponseBodyDataBookSpecTotalSearchRate self = new TravelokaBookResponseBodyDataBookSpecTotalSearchRate();
            return TeaModel.build(map, self);
        }

        public TravelokaBookResponseBodyDataBookSpecTotalSearchRate setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookResponseBodyDataBookSpecTotalSearchRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaBookResponseBodyDataBookSpecTotalSearchRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaBookResponseBodyDataBookSpecTotalSearchRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaBookResponseBodyDataBookSpecTotalSearchRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaBookResponseBodyDataBookSpec extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        /**
         * <strong>example:</strong>
         * <p>2026-11-01</p>
         */
        @NameInMap("checkInDate")
        public String checkInDate;

        /**
         * <strong>example:</strong>
         * <p>2026-11-03</p>
         */
        @NameInMap("checkOutDate")
        public String checkOutDate;

        @NameInMap("contact")
        public TravelokaBookResponseBodyDataBookSpecContact contact;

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
         * <p>1</p>
         */
        @NameInMap("numRooms")
        public Integer numRooms;

        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("providerHotelId")
        public String providerHotelId;

        /**
         * <strong>example:</strong>
         * <p>PAY_NOW</p>
         */
        @NameInMap("rateType")
        public String rateType;

        @NameInMap("roomSpecs")
        public java.util.List<TravelokaBookResponseBodyDataBookSpecRoomSpecs> roomSpecs;

        @NameInMap("sellingRate")
        public TravelokaBookResponseBodyDataBookSpecSellingRate sellingRate;

        @NameInMap("totalSearchRate")
        public TravelokaBookResponseBodyDataBookSpecTotalSearchRate totalSearchRate;

        /**
         * <strong>example:</strong>
         * <p>U1</p>
         */
        @NameInMap("uniqueId")
        public String uniqueId;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("wifiIncluded")
        public Boolean wifiIncluded;

        public static TravelokaBookResponseBodyDataBookSpec build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookResponseBodyDataBookSpec self = new TravelokaBookResponseBodyDataBookSpec();
            return TeaModel.build(map, self);
        }

        public TravelokaBookResponseBodyDataBookSpec setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookResponseBodyDataBookSpec setCheckInDate(String checkInDate) {
            this.checkInDate = checkInDate;
            return this;
        }
        public String getCheckInDate() {
            return this.checkInDate;
        }

        public TravelokaBookResponseBodyDataBookSpec setCheckOutDate(String checkOutDate) {
            this.checkOutDate = checkOutDate;
            return this;
        }
        public String getCheckOutDate() {
            return this.checkOutDate;
        }

        public TravelokaBookResponseBodyDataBookSpec setContact(TravelokaBookResponseBodyDataBookSpecContact contact) {
            this.contact = contact;
            return this;
        }
        public TravelokaBookResponseBodyDataBookSpecContact getContact() {
            return this.contact;
        }

        public TravelokaBookResponseBodyDataBookSpec setNumAdults(Integer numAdults) {
            this.numAdults = numAdults;
            return this;
        }
        public Integer getNumAdults() {
            return this.numAdults;
        }

        public TravelokaBookResponseBodyDataBookSpec setNumChildren(Integer numChildren) {
            this.numChildren = numChildren;
            return this;
        }
        public Integer getNumChildren() {
            return this.numChildren;
        }

        public TravelokaBookResponseBodyDataBookSpec setNumRooms(Integer numRooms) {
            this.numRooms = numRooms;
            return this;
        }
        public Integer getNumRooms() {
            return this.numRooms;
        }

        public TravelokaBookResponseBodyDataBookSpec setProviderHotelId(String providerHotelId) {
            this.providerHotelId = providerHotelId;
            return this;
        }
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        public TravelokaBookResponseBodyDataBookSpec setRateType(String rateType) {
            this.rateType = rateType;
            return this;
        }
        public String getRateType() {
            return this.rateType;
        }

        public TravelokaBookResponseBodyDataBookSpec setRoomSpecs(java.util.List<TravelokaBookResponseBodyDataBookSpecRoomSpecs> roomSpecs) {
            this.roomSpecs = roomSpecs;
            return this;
        }
        public java.util.List<TravelokaBookResponseBodyDataBookSpecRoomSpecs> getRoomSpecs() {
            return this.roomSpecs;
        }

        public TravelokaBookResponseBodyDataBookSpec setSellingRate(TravelokaBookResponseBodyDataBookSpecSellingRate sellingRate) {
            this.sellingRate = sellingRate;
            return this;
        }
        public TravelokaBookResponseBodyDataBookSpecSellingRate getSellingRate() {
            return this.sellingRate;
        }

        public TravelokaBookResponseBodyDataBookSpec setTotalSearchRate(TravelokaBookResponseBodyDataBookSpecTotalSearchRate totalSearchRate) {
            this.totalSearchRate = totalSearchRate;
            return this;
        }
        public TravelokaBookResponseBodyDataBookSpecTotalSearchRate getTotalSearchRate() {
            return this.totalSearchRate;
        }

        public TravelokaBookResponseBodyDataBookSpec setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
            return this;
        }
        public String getUniqueId() {
            return this.uniqueId;
        }

        public TravelokaBookResponseBodyDataBookSpec setWifiIncluded(Boolean wifiIncluded) {
            this.wifiIncluded = wifiIncluded;
            return this;
        }
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

    }

    public static class TravelokaBookResponseBodyData extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        @NameInMap("bookSpec")
        public TravelokaBookResponseBodyDataBookSpec bookSpec;

        /**
         * <strong>example:</strong>
         * <p>IO1</p>
         */
        @NameInMap("bookingToken")
        public String bookingToken;

        @NameInMap("failureReason")
        public String failureReason;

        /**
         * <strong>example:</strong>
         * <p>OK</p>
         */
        @NameInMap("status")
        public String status;

        public static TravelokaBookResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookResponseBodyData self = new TravelokaBookResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaBookResponseBodyData setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookResponseBodyData setBookSpec(TravelokaBookResponseBodyDataBookSpec bookSpec) {
            this.bookSpec = bookSpec;
            return this;
        }
        public TravelokaBookResponseBodyDataBookSpec getBookSpec() {
            return this.bookSpec;
        }

        public TravelokaBookResponseBodyData setBookingToken(String bookingToken) {
            this.bookingToken = bookingToken;
            return this;
        }
        public String getBookingToken() {
            return this.bookingToken;
        }

        public TravelokaBookResponseBodyData setFailureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }
        public String getFailureReason() {
            return this.failureReason;
        }

        public TravelokaBookResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
