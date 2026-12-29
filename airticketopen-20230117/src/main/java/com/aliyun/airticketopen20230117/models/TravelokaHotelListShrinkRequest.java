// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaHotelListShrinkRequest extends TeaModel {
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
    public String providerHotelIdsShrink;

    /**
     * <strong>example:</strong>
     * <p>[&quot;PAY_NOW&quot;]</p>
     */
    @NameInMap("rateTypes")
    public String rateTypesShrink;

    /**
     * <strong>example:</strong>
     * <p>ID</p>
     */
    @NameInMap("sourceMarket")
    public String sourceMarket;

    public static TravelokaHotelListShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaHotelListShrinkRequest self = new TravelokaHotelListShrinkRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaHotelListShrinkRequest setCache(Boolean cache) {
        this.cache = cache;
        return this;
    }
    public Boolean getCache() {
        return this.cache;
    }

    public TravelokaHotelListShrinkRequest setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
        return this;
    }
    public String getCheckInDate() {
        return this.checkInDate;
    }

    public TravelokaHotelListShrinkRequest setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
        return this;
    }
    public String getCheckOutDate() {
        return this.checkOutDate;
    }

    public TravelokaHotelListShrinkRequest setChildrenAgesShrink(String childrenAgesShrink) {
        this.childrenAgesShrink = childrenAgesShrink;
        return this;
    }
    public String getChildrenAgesShrink() {
        return this.childrenAgesShrink;
    }

    public TravelokaHotelListShrinkRequest setCurrency(String currency) {
        this.currency = currency;
        return this;
    }
    public String getCurrency() {
        return this.currency;
    }

    public TravelokaHotelListShrinkRequest setHotelRatePlanType(String hotelRatePlanType) {
        this.hotelRatePlanType = hotelRatePlanType;
        return this;
    }
    public String getHotelRatePlanType() {
        return this.hotelRatePlanType;
    }

    public TravelokaHotelListShrinkRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public TravelokaHotelListShrinkRequest setNumAdults(Integer numAdults) {
        this.numAdults = numAdults;
        return this;
    }
    public Integer getNumAdults() {
        return this.numAdults;
    }

    public TravelokaHotelListShrinkRequest setNumChildren(Integer numChildren) {
        this.numChildren = numChildren;
        return this;
    }
    public Integer getNumChildren() {
        return this.numChildren;
    }

    public TravelokaHotelListShrinkRequest setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
        return this;
    }
    public Integer getNumRooms() {
        return this.numRooms;
    }

    public TravelokaHotelListShrinkRequest setProviderHotelIdsShrink(String providerHotelIdsShrink) {
        this.providerHotelIdsShrink = providerHotelIdsShrink;
        return this;
    }
    public String getProviderHotelIdsShrink() {
        return this.providerHotelIdsShrink;
    }

    public TravelokaHotelListShrinkRequest setRateTypesShrink(String rateTypesShrink) {
        this.rateTypesShrink = rateTypesShrink;
        return this;
    }
    public String getRateTypesShrink() {
        return this.rateTypesShrink;
    }

    public TravelokaHotelListShrinkRequest setSourceMarket(String sourceMarket) {
        this.sourceMarket = sourceMarket;
        return this;
    }
    public String getSourceMarket() {
        return this.sourceMarket;
    }

}
