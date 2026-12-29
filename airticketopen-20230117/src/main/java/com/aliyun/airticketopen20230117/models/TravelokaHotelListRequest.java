// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaHotelListRequest extends TeaModel {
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

    public static TravelokaHotelListRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaHotelListRequest self = new TravelokaHotelListRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaHotelListRequest setCache(Boolean cache) {
        this.cache = cache;
        return this;
    }
    public Boolean getCache() {
        return this.cache;
    }

    public TravelokaHotelListRequest setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
        return this;
    }
    public String getCheckInDate() {
        return this.checkInDate;
    }

    public TravelokaHotelListRequest setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
        return this;
    }
    public String getCheckOutDate() {
        return this.checkOutDate;
    }

    public TravelokaHotelListRequest setChildrenAges(java.util.List<Integer> childrenAges) {
        this.childrenAges = childrenAges;
        return this;
    }
    public java.util.List<Integer> getChildrenAges() {
        return this.childrenAges;
    }

    public TravelokaHotelListRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }
    public String getCurrency() {
        return this.currency;
    }

    public TravelokaHotelListRequest setHotelRatePlanType(String hotelRatePlanType) {
        this.hotelRatePlanType = hotelRatePlanType;
        return this;
    }
    public String getHotelRatePlanType() {
        return this.hotelRatePlanType;
    }

    public TravelokaHotelListRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public TravelokaHotelListRequest setNumAdults(Integer numAdults) {
        this.numAdults = numAdults;
        return this;
    }
    public Integer getNumAdults() {
        return this.numAdults;
    }

    public TravelokaHotelListRequest setNumChildren(Integer numChildren) {
        this.numChildren = numChildren;
        return this;
    }
    public Integer getNumChildren() {
        return this.numChildren;
    }

    public TravelokaHotelListRequest setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
        return this;
    }
    public Integer getNumRooms() {
        return this.numRooms;
    }

    public TravelokaHotelListRequest setProviderHotelIds(java.util.List<String> providerHotelIds) {
        this.providerHotelIds = providerHotelIds;
        return this;
    }
    public java.util.List<String> getProviderHotelIds() {
        return this.providerHotelIds;
    }

    public TravelokaHotelListRequest setRateTypes(java.util.List<String> rateTypes) {
        this.rateTypes = rateTypes;
        return this;
    }
    public java.util.List<String> getRateTypes() {
        return this.rateTypes;
    }

    public TravelokaHotelListRequest setSourceMarket(String sourceMarket) {
        this.sourceMarket = sourceMarket;
        return this;
    }
    public String getSourceMarket() {
        return this.sourceMarket;
    }

}
