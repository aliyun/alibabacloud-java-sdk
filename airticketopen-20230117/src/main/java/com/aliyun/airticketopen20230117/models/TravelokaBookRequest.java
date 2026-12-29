// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBookRequest extends TeaModel {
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

    /**
     * <strong>example:</strong>
     * <p>[8]</p>
     */
    @NameInMap("childrenAges")
    public java.util.List<Integer> childrenAges;

    @NameInMap("contact")
    public TravelokaBookRequestContact contact;

    @NameInMap("guests")
    public java.util.List<TravelokaBookRequestGuests> guests;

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
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>H001</p>
     */
    @NameInMap("providerHotelId")
    public String providerHotelId;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("roomSpecs")
    public java.util.List<TravelokaBookRequestRoomSpecs> roomSpecs;

    @NameInMap("specialRequest")
    public String specialRequest;

    /**
     * <strong>example:</strong>
     * <p>U1</p>
     */
    @NameInMap("uniqueId")
    public String uniqueId;

    public static TravelokaBookRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBookRequest self = new TravelokaBookRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaBookRequest setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
        return this;
    }
    public String getCheckInDate() {
        return this.checkInDate;
    }

    public TravelokaBookRequest setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
        return this;
    }
    public String getCheckOutDate() {
        return this.checkOutDate;
    }

    public TravelokaBookRequest setChildrenAges(java.util.List<Integer> childrenAges) {
        this.childrenAges = childrenAges;
        return this;
    }
    public java.util.List<Integer> getChildrenAges() {
        return this.childrenAges;
    }

    public TravelokaBookRequest setContact(TravelokaBookRequestContact contact) {
        this.contact = contact;
        return this;
    }
    public TravelokaBookRequestContact getContact() {
        return this.contact;
    }

    public TravelokaBookRequest setGuests(java.util.List<TravelokaBookRequestGuests> guests) {
        this.guests = guests;
        return this;
    }
    public java.util.List<TravelokaBookRequestGuests> getGuests() {
        return this.guests;
    }

    public TravelokaBookRequest setNumAdults(Integer numAdults) {
        this.numAdults = numAdults;
        return this;
    }
    public Integer getNumAdults() {
        return this.numAdults;
    }

    public TravelokaBookRequest setNumChildren(Integer numChildren) {
        this.numChildren = numChildren;
        return this;
    }
    public Integer getNumChildren() {
        return this.numChildren;
    }

    public TravelokaBookRequest setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
        return this;
    }
    public Integer getNumRooms() {
        return this.numRooms;
    }

    public TravelokaBookRequest setProviderHotelId(String providerHotelId) {
        this.providerHotelId = providerHotelId;
        return this;
    }
    public String getProviderHotelId() {
        return this.providerHotelId;
    }

    public TravelokaBookRequest setRoomSpecs(java.util.List<TravelokaBookRequestRoomSpecs> roomSpecs) {
        this.roomSpecs = roomSpecs;
        return this;
    }
    public java.util.List<TravelokaBookRequestRoomSpecs> getRoomSpecs() {
        return this.roomSpecs;
    }

    public TravelokaBookRequest setSpecialRequest(String specialRequest) {
        this.specialRequest = specialRequest;
        return this;
    }
    public String getSpecialRequest() {
        return this.specialRequest;
    }

    public TravelokaBookRequest setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }
    public String getUniqueId() {
        return this.uniqueId;
    }

    public static class TravelokaBookRequestContact extends TeaModel {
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

        public static TravelokaBookRequestContact build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookRequestContact self = new TravelokaBookRequestContact();
            return TeaModel.build(map, self);
        }

        public TravelokaBookRequestContact setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookRequestContact setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public TravelokaBookRequestContact setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public String getFirstName() {
            return this.firstName;
        }

        public TravelokaBookRequestContact setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public String getLastName() {
            return this.lastName;
        }

        public TravelokaBookRequestContact setPersonTitle(String personTitle) {
            this.personTitle = personTitle;
            return this;
        }
        public String getPersonTitle() {
            return this.personTitle;
        }

        public TravelokaBookRequestContact setPhone(java.util.List<String> phone) {
            this.phone = phone;
            return this;
        }
        public java.util.List<String> getPhone() {
            return this.phone;
        }

    }

    public static class TravelokaBookRequestGuests extends TeaModel {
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

        public static TravelokaBookRequestGuests build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookRequestGuests self = new TravelokaBookRequestGuests();
            return TeaModel.build(map, self);
        }

        public TravelokaBookRequestGuests setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookRequestGuests setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public String getFirstName() {
            return this.firstName;
        }

        public TravelokaBookRequestGuests setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public String getLastName() {
            return this.lastName;
        }

        public TravelokaBookRequestGuests setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class TravelokaBookRequestRoomSpecsSellingRate extends TeaModel {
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

        public static TravelokaBookRequestRoomSpecsSellingRate build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookRequestRoomSpecsSellingRate self = new TravelokaBookRequestRoomSpecsSellingRate();
            return TeaModel.build(map, self);
        }

        public TravelokaBookRequestRoomSpecsSellingRate setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookRequestRoomSpecsSellingRate setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public String getCurrency() {
            return this.currency;
        }

        public TravelokaBookRequestRoomSpecsSellingRate setFees(Double fees) {
            this.fees = fees;
            return this;
        }
        public Double getFees() {
            return this.fees;
        }

        public TravelokaBookRequestRoomSpecsSellingRate setTaxes(Double taxes) {
            this.taxes = taxes;
            return this;
        }
        public Double getTaxes() {
            return this.taxes;
        }

        public TravelokaBookRequestRoomSpecsSellingRate setTotalFare(Double totalFare) {
            this.totalFare = totalFare;
            return this;
        }
        public Double getTotalFare() {
            return this.totalFare;
        }

    }

    public static class TravelokaBookRequestRoomSpecs extends TeaModel {
        @NameInMap("TracerId")
        public String tracerId;

        /**
         * <p>This parameter is required.</p>
         * 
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
         * <p>This parameter is required.</p>
         * 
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
        public TravelokaBookRequestRoomSpecsSellingRate sellingRate;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("wifiIncluded")
        public Boolean wifiIncluded;

        public static TravelokaBookRequestRoomSpecs build(java.util.Map<String, ?> map) throws Exception {
            TravelokaBookRequestRoomSpecs self = new TravelokaBookRequestRoomSpecs();
            return TeaModel.build(map, self);
        }

        public TravelokaBookRequestRoomSpecs setTracerId(String tracerId) {
            this.tracerId = tracerId;
            return this;
        }
        public String getTracerId() {
            return this.tracerId;
        }

        public TravelokaBookRequestRoomSpecs setAvailabilityToken(String availabilityToken) {
            this.availabilityToken = availabilityToken;
            return this;
        }
        public String getAvailabilityToken() {
            return this.availabilityToken;
        }

        public TravelokaBookRequestRoomSpecs setBreakfastIncluded(Boolean breakfastIncluded) {
            this.breakfastIncluded = breakfastIncluded;
            return this;
        }
        public Boolean getBreakfastIncluded() {
            return this.breakfastIncluded;
        }

        public TravelokaBookRequestRoomSpecs setProviderHotelRoomId(String providerHotelRoomId) {
            this.providerHotelRoomId = providerHotelRoomId;
            return this;
        }
        public String getProviderHotelRoomId() {
            return this.providerHotelRoomId;
        }

        public TravelokaBookRequestRoomSpecs setRefundable(Boolean refundable) {
            this.refundable = refundable;
            return this;
        }
        public Boolean getRefundable() {
            return this.refundable;
        }

        public TravelokaBookRequestRoomSpecs setSellingRate(TravelokaBookRequestRoomSpecsSellingRate sellingRate) {
            this.sellingRate = sellingRate;
            return this;
        }
        public TravelokaBookRequestRoomSpecsSellingRate getSellingRate() {
            return this.sellingRate;
        }

        public TravelokaBookRequestRoomSpecs setWifiIncluded(Boolean wifiIncluded) {
            this.wifiIncluded = wifiIncluded;
            return this;
        }
        public Boolean getWifiIncluded() {
            return this.wifiIncluded;
        }

    }

}
