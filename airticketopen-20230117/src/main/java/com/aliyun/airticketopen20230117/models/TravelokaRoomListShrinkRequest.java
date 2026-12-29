// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaRoomListShrinkRequest extends TeaModel {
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
    public String childrenAgesShrink;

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
    public String rateTypesShrink;

    public static TravelokaRoomListShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaRoomListShrinkRequest self = new TravelokaRoomListShrinkRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaRoomListShrinkRequest setAccountNo(Long accountNo) {
        this.accountNo = accountNo;
        return this;
    }
    public Long getAccountNo() {
        return this.accountNo;
    }

    public TravelokaRoomListShrinkRequest setAvailabilityToken(String availabilityToken) {
        this.availabilityToken = availabilityToken;
        return this;
    }
    public String getAvailabilityToken() {
        return this.availabilityToken;
    }

    public TravelokaRoomListShrinkRequest setCache(Boolean cache) {
        this.cache = cache;
        return this;
    }
    public Boolean getCache() {
        return this.cache;
    }

    public TravelokaRoomListShrinkRequest setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
        return this;
    }
    public String getCheckInDate() {
        return this.checkInDate;
    }

    public TravelokaRoomListShrinkRequest setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
        return this;
    }
    public String getCheckOutDate() {
        return this.checkOutDate;
    }

    public TravelokaRoomListShrinkRequest setChildrenAgesShrink(String childrenAgesShrink) {
        this.childrenAgesShrink = childrenAgesShrink;
        return this;
    }
    public String getChildrenAgesShrink() {
        return this.childrenAgesShrink;
    }

    public TravelokaRoomListShrinkRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }
    public String getCurrency() {
        return this.currency;
    }

    public TravelokaRoomListShrinkRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public TravelokaRoomListShrinkRequest setNumAdults(Integer numAdults) {
        this.numAdults = numAdults;
        return this;
    }
    public Integer getNumAdults() {
        return this.numAdults;
    }

    public TravelokaRoomListShrinkRequest setNumChildren(Integer numChildren) {
        this.numChildren = numChildren;
        return this;
    }
    public Integer getNumChildren() {
        return this.numChildren;
    }

    public TravelokaRoomListShrinkRequest setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
        return this;
    }
    public Integer getNumRooms() {
        return this.numRooms;
    }

    public TravelokaRoomListShrinkRequest setProviderHotelId(String providerHotelId) {
        this.providerHotelId = providerHotelId;
        return this;
    }
    public String getProviderHotelId() {
        return this.providerHotelId;
    }

    public TravelokaRoomListShrinkRequest setProviderHotelRoomId(String providerHotelRoomId) {
        this.providerHotelRoomId = providerHotelRoomId;
        return this;
    }
    public String getProviderHotelRoomId() {
        return this.providerHotelRoomId;
    }

    public TravelokaRoomListShrinkRequest setRateTypesShrink(String rateTypesShrink) {
        this.rateTypesShrink = rateTypesShrink;
        return this;
    }
    public String getRateTypesShrink() {
        return this.rateTypesShrink;
    }

}
