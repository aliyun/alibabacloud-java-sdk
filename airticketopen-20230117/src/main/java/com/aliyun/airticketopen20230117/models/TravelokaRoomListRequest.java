// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaRoomListRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("AccountNo")
    public Long accountNo;

    /**
     * <strong>example:</strong>
     * <p>T1</p>
     */
    @NameInMap("availabilityToken")
    public String availabilityToken;

    /**
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("cache")
    public Boolean cache;

    /**
     * <strong>example:</strong>
     * <p>2026-08-16</p>
     */
    @NameInMap("checkInDate")
    public String checkInDate;

    /**
     * <strong>example:</strong>
     * <p>2026-08-18</p>
     */
    @NameInMap("checkOutDate")
    public String checkOutDate;

    /**
     * <strong>example:</strong>
     * <p>[8]</p>
     */
    @NameInMap("childrenAges")
    public java.util.List<Integer> childrenAges;

    /**
     * <strong>example:</strong>
     * <p>USD</p>
     */
    @NameInMap("currency")
    public String currency;

    /**
     * <strong>example:</strong>
     * <p>en_US</p>
     */
    @NameInMap("locale")
    public String locale;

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
     * <p>R001</p>
     */
    @NameInMap("providerHotelRoomId")
    public String providerHotelRoomId;

    /**
     * <strong>example:</strong>
     * <p>[&quot;PAY_NOW&quot;]</p>
     */
    @NameInMap("rateTypes")
    public java.util.List<String> rateTypes;

    public static TravelokaRoomListRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaRoomListRequest self = new TravelokaRoomListRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaRoomListRequest setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
        return this;
    }
    public Long getAccountNo() {
        return this.accountNo;
    }

    public TravelokaRoomListRequest setAvailabilityToken(String availabilityToken) {
        this.availabilityToken = availabilityToken;
        return this;
    }
    public String getAvailabilityToken() {
        return this.availabilityToken;
    }

    public TravelokaRoomListRequest setCache(Boolean cache) {
        this.cache = cache;
        return this;
    }
    public Boolean getCache() {
        return this.cache;
    }

    public TravelokaRoomListRequest setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
        return this;
    }
    public String getCheckInDate() {
        return this.checkInDate;
    }

    public TravelokaRoomListRequest setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
        return this;
    }
    public String getCheckOutDate() {
        return this.checkOutDate;
    }

    public TravelokaRoomListRequest setChildrenAges(java.util.List<Integer> childrenAges) {
        this.childrenAges = childrenAges;
        return this;
    }
    public java.util.List<Integer> getChildrenAges() {
        return this.childrenAges;
    }

    public TravelokaRoomListRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }
    public String getCurrency() {
        return this.currency;
    }

    public TravelokaRoomListRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public TravelokaRoomListRequest setNumAdults(Integer numAdults) {
        this.numAdults = numAdults;
        return this;
    }
    public Integer getNumAdults() {
        return this.numAdults;
    }

    public TravelokaRoomListRequest setNumChildren(Integer numChildren) {
        this.numChildren = numChildren;
        return this;
    }
    public Integer getNumChildren() {
        return this.numChildren;
    }

    public TravelokaRoomListRequest setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
        return this;
    }
    public Integer getNumRooms() {
        return this.numRooms;
    }

    public TravelokaRoomListRequest setProviderHotelId(String providerHotelId) {
        this.providerHotelId = providerHotelId;
        return this;
    }
    public String getProviderHotelId() {
        return this.providerHotelId;
    }

    public TravelokaRoomListRequest setProviderHotelRoomId(String providerHotelRoomId) {
        this.providerHotelRoomId = providerHotelRoomId;
        return this;
    }
    public String getProviderHotelRoomId() {
        return this.providerHotelRoomId;
    }

    public TravelokaRoomListRequest setRateTypes(java.util.List<String> rateTypes) {
        this.rateTypes = rateTypes;
        return this;
    }
    public java.util.List<String> getRateTypes() {
        return this.rateTypes;
    }

}
