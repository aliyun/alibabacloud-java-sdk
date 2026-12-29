// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaIssueRequest extends TeaModel {
    @NameInMap("hotelBooking")
    public TravelokaIssueRequestHotelBooking hotelBooking;

    public static TravelokaIssueRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaIssueRequest self = new TravelokaIssueRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaIssueRequest setHotelBooking(TravelokaIssueRequestHotelBooking hotelBooking) {
        this.hotelBooking = hotelBooking;
        return this;
    }
    public TravelokaIssueRequestHotelBooking getHotelBooking() {
        return this.hotelBooking;
    }

    public static class TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests extends TeaModel {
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

        public static TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests self = new TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public String getFirstName() {
            return this.firstName;
        }

        public TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public String getLastName() {
            return this.lastName;
        }

        public TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class TravelokaIssueRequestHotelBookingRoomsGuestInfo extends TeaModel {
        @NameInMap("guests")
        public java.util.List<TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests> guests;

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

        public static TravelokaIssueRequestHotelBookingRoomsGuestInfo build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueRequestHotelBookingRoomsGuestInfo self = new TravelokaIssueRequestHotelBookingRoomsGuestInfo();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueRequestHotelBookingRoomsGuestInfo setGuests(java.util.List<TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests> guests) {
            this.guests = guests;
            return this;
        }
        public java.util.List<TravelokaIssueRequestHotelBookingRoomsGuestInfoGuests> getGuests() {
            return this.guests;
        }

        public TravelokaIssueRequestHotelBookingRoomsGuestInfo setNumAdults(Integer numAdults) {
            this.numAdults = numAdults;
            return this;
        }
        public Integer getNumAdults() {
            return this.numAdults;
        }

        public TravelokaIssueRequestHotelBookingRoomsGuestInfo setNumChildren(Integer numChildren) {
            this.numChildren = numChildren;
            return this;
        }
        public Integer getNumChildren() {
            return this.numChildren;
        }

    }

    public static class TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate extends TeaModel {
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

        public static TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate self = new TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaIssueRequestHotelBookingRooms extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>T1</p>
         */
        @NameInMap("availabilityToken")
        public String availabilityToken;

        @NameInMap("guestInfo")
        public TravelokaIssueRequestHotelBookingRoomsGuestInfo guestInfo;

        @NameInMap("perRoomBookedRate")
        public TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate perRoomBookedRate;

        /**
         * <strong>example:</strong>
         * <p>R001</p>
         */
        @NameInMap("providerHotelRoomId")
        public String providerHotelRoomId;

        public static TravelokaIssueRequestHotelBookingRooms build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueRequestHotelBookingRooms self = new TravelokaIssueRequestHotelBookingRooms();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueRequestHotelBookingRooms setAvailabilityToken(String availabilityToken) {
            this.availabilityToken = availabilityToken;
            return this;
        }
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        public TravelokaIssueRequestHotelBookingRooms setGuestInfo(TravelokaIssueRequestHotelBookingRoomsGuestInfo guestInfo) {
            this.guestInfo = guestInfo;
            return this;
        }
        public TravelokaIssueRequestHotelBookingRoomsGuestInfo getGuestInfo() {
            return this.guestInfo;
        }

        public TravelokaIssueRequestHotelBookingRooms setPerRoomBookedRate(TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate perRoomBookedRate) {
            this.perRoomBookedRate = perRoomBookedRate;
            return this;
        }
        public TravelokaIssueRequestHotelBookingRoomsPerRoomBookedRate getPerRoomBookedRate() {
            return this.perRoomBookedRate;
        }

        public TravelokaIssueRequestHotelBookingRooms setProviderHotelRoomId(String providerHotelRoomId) {
            this.providerHotelRoomId = providerHotelRoomId;
            return this;
        }
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

    }

    public static class TravelokaIssueRequestHotelBooking extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>IO1</p>
         */
        @NameInMap("bookingToken")
        public String bookingToken;

        /**
         * <strong>example:</strong>
         * <p>H001</p>
         */
        @NameInMap("providerHotelId")
        public String providerHotelId;

        @NameInMap("rooms")
        public java.util.List<TravelokaIssueRequestHotelBookingRooms> rooms;

        /**
         * <strong>example:</strong>
         * <p>U1</p>
         */
        @NameInMap("uniqueId")
        public String uniqueId;

        public static TravelokaIssueRequestHotelBooking build(java.util.Map<String, ?> map) throws Exception {
            TravelokaIssueRequestHotelBooking self = new TravelokaIssueRequestHotelBooking();
            return TeaModel.build(map, self);
        }

        public TravelokaIssueRequestHotelBooking setBookingToken(String bookingToken) {
            this.bookingToken = bookingToken;
            return this;
        }
        public String getBookingToken() {
            return this.bookingToken;
        }

        public TravelokaIssueRequestHotelBooking setProviderHotelId(String providerHotelId) {
            this.providerHotelId = providerHotelId;
            return this;
        }
        public String getProviderHotelId() {
            return this.providerHotelId;
        }

        public TravelokaIssueRequestHotelBooking setRooms(java.util.List<TravelokaIssueRequestHotelBookingRooms> rooms) {
            this.rooms = rooms;
            return this;
        }
        public java.util.List<TravelokaIssueRequestHotelBookingRooms> getRooms() {
            return this.rooms;
        }

        public TravelokaIssueRequestHotelBooking setUniqueId(String uniqueId) {
            this.uniqueId = uniqueId;
            return this;
        }
        public String getUniqueId() {
            return this.uniqueId;
        }

    }

}
