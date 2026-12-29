// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaIssueResponseBody extends TeaModel {
    @NameInMap("Data")
    public TravelokaIssueResponseBodyData data;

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

    public static TravelokaIssueResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TravelokaIssueResponseBody self = new TravelokaIssueResponseBody();
        return TeaModel.build(map, self);
    }

    public TravelokaIssueResponseBody setData(TravelokaIssueResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TravelokaIssueResponseBodyData getData() {
        return this.data;
    }

    public TravelokaIssueResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TravelokaIssueResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TravelokaIssueResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public TravelokaIssueResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public TravelokaIssueResponseBody setTracerId(String tracerId) {
        this.tracerId = tracerId;
        return this;
    }
    public String getTracerId() {
        return this.tracerId;
    }

    public static class TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests extends TeaModel {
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

        public static TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests self = new TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public String getFirstName() {
            return this.firstName;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public String getLastName() {
            return this.lastName;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class TravelokaIssueResponseBodyDataBookingRoomsGuestInfo extends TeaModel {
        @NameInMap("guests")
        public java.util.List<TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests> guests;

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

        public static TravelokaIssueResponseBodyDataBookingRoomsGuestInfo build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueResponseBodyDataBookingRoomsGuestInfo self = new TravelokaIssueResponseBodyDataBookingRoomsGuestInfo();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfo setGuests(java.util.List<TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests> guests) {
            this.guests = guests;
            return this;
        }
        public java.util.List<TravelokaIssueResponseBodyDataBookingRoomsGuestInfoGuests> getGuests() {
            return this.guests;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfo setNumAdults(Integer numAdults) {
            this.numAdults = numAdults;
            return this;
        }
        public Integer getNumAdults() {
            return this.numAdults;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfo setNumChildren(Integer numChildren) {
            this.numChildren = numChildren;
            return this;
        }
        public Integer getNumChildren() {
            return this.numChildren;
        }

    }

    public static class TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate extends TeaModel {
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

        public static TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate self = new TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaIssueResponseBodyDataBookingRooms extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>T1</p>
         */
        @NameInMap("availabilityToken")
        public String availabilityToken;

        @NameInMap("guestInfo")
        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfo guestInfo;

        /**
         * <strong>example:</strong>
         * <p>ON123456-1</p>
         */
        @NameInMap("hotelRoomBookingId")
        public String hotelRoomBookingId;

        @NameInMap("perRoomBookedRate")
        public TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate perRoomBookedRate;

        /**
         * <strong>example:</strong>
         * <p>R001</p>
         */
        @NameInMap("providerHotelRoomId")
        public String providerHotelRoomId;

        public static TravelokaIssueResponseBodyDataBookingRooms build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueResponseBodyDataBookingRooms self = new TravelokaIssueResponseBodyDataBookingRooms();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueResponseBodyDataBookingRooms setAvailabilityToken(String availabilityToken) {
            this.availabilityToken = availabilityToken;
            return this;
        }
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        public TravelokaIssueResponseBodyDataBookingRooms setGuestInfo(TravelokaIssueResponseBodyDataBookingRoomsGuestInfo guestInfo) {
            this.guestInfo = guestInfo;
            return this;
        }
        public TravelokaIssueResponseBodyDataBookingRoomsGuestInfo getGuestInfo() {
            return this.guestInfo;
        }

        public TravelokaIssueResponseBodyDataBookingRooms setHotelRoomBookingId(String hotelRoomBookingId) {
            this.hotelRoomBookingId = hotelRoomBookingId;
            return this;
        }
        public String getHotelRoomBookingId() {
            return this.hotelRoomBookingId;
        }

        public TravelokaIssueResponseBodyDataBookingRooms setPerRoomBookedRate(TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate perRoomBookedRate) {
            this.perRoomBookedRate = perRoomBookedRate;
            return this;
        }
        public TravelokaIssueResponseBodyDataBookingRoomsPerRoomBookedRate getPerRoomBookedRate() {
            return this.perRoomBookedRate;
        }

        public TravelokaIssueResponseBodyDataBookingRooms setProviderHotelRoomId(String providerHotelRoomId) {
            this.providerHotelRoomId = providerHotelRoomId;
            return this;
        }
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

    }

    public static class TravelokaIssueResponseBodyDataBooking extends TeaModel {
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

        @NameInMap("rooms")
        public java.util.List<TravelokaIssueResponseBodyDataBookingRooms> rooms;

        /**
         * <strong>example:</strong>
         * <p>FLIGGY_GLOBAL_HOTEL</p>
         */
        @NameInMap("sourceProvider")
        public String sourceProvider;

        /**
         * <strong>example:</strong>
         * <p>U1</p>
         */
        @NameInMap("uniqueId")
        public String uniqueId;

        public static TravelokaIssueResponseBodyDataBooking build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueResponseBodyDataBooking self = new TravelokaIssueResponseBodyDataBooking();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueResponseBodyDataBooking setIssuanceId(String issuanceId) {
            this.issuanceId = issuanceId;
            return this;
        }
        public String getIssuanceId() {
            return this.issuanceId;
        }

        public TravelokaIssueResponseBodyDataBooking setProviderHotelId(String providerHotelId) {
            this.providerHotelId = providerHotelId;
            return this;
        }
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        public TravelokaIssueResponseBodyDataBooking setRooms(java.util.List<TravelokaIssueResponseBodyDataBookingRooms> rooms) {
            this.rooms = rooms;
            return this;
        }
        public java.util.List<TravelokaIssueResponseBodyDataBookingRooms> getRooms() {
            return this.rooms;
        }

        public TravelokaIssueResponseBodyDataBooking setSourceProvider(String sourceProvider) {
            this.sourceProvider = sourceProvider;
            return this;
        }
        public String getSourceProvider() {
            return this.sourceProvider;
        }

        public TravelokaIssueResponseBodyDataBooking setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
            return this;
        }
        public String getUniqueId() {
            return this.uniqueId;
        }

    }

    public static class TravelokaIssueResponseBodyData extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        @NameInMap("booking")
        public TravelokaIssueResponseBodyDataBooking booking;

        /**
         * <strong>example:</strong>
         * <p>SOLD_OUT</p>
         */
        @NameInMap("failureReason")
        public String failureReason;

        /**
         * <strong>example:</strong>
         * <p>OK</p>
         */
        @NameInMap("status")
        public String status;

        public static TravelokaIssueResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueResponseBodyData self = new TravelokaIssueResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueResponseBodyData setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaIssueResponseBodyData setBooking(TravelokaIssueResponseBodyDataBooking booking) {
            this.booking = booking;
            return this;
        }
        public TravelokaIssueResponseBodyDataBooking getBooking() {
            return this.booking;
        }

        public TravelokaIssueResponseBodyData setFailureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }
        public String getFailureReason() {
            return this.failureReason;
        }

        public TravelokaIssueResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
