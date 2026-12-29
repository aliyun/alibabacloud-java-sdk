// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBulkRoomListRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("cache")
    public Boolean cache;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("cheapestOnly")
    public Boolean cheapestOnly;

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
     * <p>RETAIL</p>
     */
    @NameInMap("hotelRatePlanType")
    public String hotelRatePlanType;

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
     * <p>[&quot;H001&quot;,&quot;H002&quot;]</p>
     */
    @NameInMap("providerHotelIds")
    public java.util.List<String> providerHotelIds;

    /**
     * <strong>example:</strong>
     * <p>[&quot;PAY_NOW&quot;]</p>
     */
    @NameInMap("rateTypes")
    public java.util.List<String> rateTypes;

    /**
     * <strong>example:</strong>
     * <p>ID</p>
     */
    @NameInMap("sourceMarket")
    public String sourceMarket;

    public static TravelokaBulkRoomListRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBulkRoomListRequest self = new TravelokaBulkRoomListRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaBulkRoomListRequest setCache(Boolean cache) {
        this.cache = cache;
        return this;
    }
    public Boolean getCache() {
        return this.cache;
    }

    public TravelokaBulkRoomListRequest setCheapestOnly(Boolean cheapestOnly) {
        this.cheapestOnly = cheapestOnly;
        return this;
    }
    public Boolean getCheapestOnly() {
        return this.cheapestOnly;
    }

    public TravelokaBulkRoomListRequest setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
        return this;
    }
    public String getCheckInDate() {
        return this.checkInDate;
    }

    public TravelokaBulkRoomListRequest setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
        return this;
    }
    public String getCheckOutDate() {
        return this.checkOutDate;
    }

    public TravelokaBulkRoomListRequest setChildrenAges(java.util.List<Integer> childrenAges) {
        this.childrenAges = childrenAges;
        return this;
    }
    public java.util.List<Integer> getChildrenAges() {
        return this.childrenAges;
    }

    public TravelokaBulkRoomListRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }
    public String getCurrency() {
        return this.currency;
    }

    public TravelokaBulkRoomListRequest setHotelRatePlanType(String hotelRatePlanType) {
        this.hotelRatePlanType = hotelRatePlanType;
        return this;
    }
    public String getHotelRatePlanType() {
        return this.hotelRatePlanType;
    }

    public TravelokaBulkRoomListRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public TravelokaBulkRoomListRequest setNumAdults(Integer numAdults) {
        this.numAdults = numAdults;
        return this;
    }
    public Integer getNumAdults() {
        return this.numAdults;
    }

    public TravelokaBulkRoomListRequest setNumChildren(Integer numChildren) {
        this.numChildren = numChildren;
        return this;
    }
    public Integer getNumChildren() {
        return this.numChildren;
    }

    public TravelokaBulkRoomListRequest setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
        return this;
    }
    public Integer getNumRooms() {
        return this.numRooms;
    }

    public TravelokaBulkRoomListRequest setProviderHotelIds(java.util.List<String> providerHotelIds) {
        this.providerHotelIds = providerHotelIds;
        return this;
    }
    public java.util.List<String> getProviderHotelIds() {
        return this.providerHotelIds;
    }

    public TravelokaBulkRoomListRequest setRateTypes(java.util.List<String> rateTypes) {
        this.rateTypes = rateTypes;
        return this;
    }
    public java.util.List<String> getRateTypes() {
        return this.rateTypes;
    }

    public TravelokaBulkRoomListRequest setSourceMarket(String sourceMarket) {
        this.sourceMarket = sourceMarket;
        return this;
    }
    public String getSourceMarket() {
        return this.sourceMarket;
    }

}
