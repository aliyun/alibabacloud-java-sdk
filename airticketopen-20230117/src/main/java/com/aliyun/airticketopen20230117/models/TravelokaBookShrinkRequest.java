// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBookShrinkRequest extends TeaModel {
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
    public String childrenAgesShrink;

    @NameInMap("contact")
    public String contactShrink;

    @NameInMap("guests")
    public String guestsShrink;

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
    public String roomSpecsShrink;

    @NameInMap("specialRequest")
    public String specialRequest;

    /**
     * <strong>example:</strong>
     * <p>U1</p>
     */
    @NameInMap("uniqueId")
    public String uniqueId;

    public static TravelokaBookShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBookShrinkRequest self = new TravelokaBookShrinkRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaBookShrinkRequest setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
        return this;
    }
    public String getCheckInDate() {
        return this.checkInDate;
    }

    public TravelokaBookShrinkRequest setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
        return this;
    }
    public String getCheckOutDate() {
        return this.checkOutDate;
    }

    public TravelokaBookShrinkRequest setChildrenAgesShrink(String childrenAgesShrink) {
        this.childrenAgesShrink = childrenAgesShrink;
        return this;
    }
    public String getChildrenAgesShrink() {
        return this.childrenAgesShrink;
    }

    public TravelokaBookShrinkRequest setContactShrink(String contactShrink) {
        this.contactShrink = contactShrink;
        return this;
    }
    public String getContactShrink() {
        return this.contactShrink;
    }

    public TravelokaBookShrinkRequest setGuestsShrink(String guestsShrink) {
        this.guestsShrink = guestsShrink;
        return this;
    }
    public String getGuestsShrink() {
        return this.guestsShrink;
    }

    public TravelokaBookShrinkRequest setNumAdults(Integer numAdults) {
        this.numAdults = numAdults;
        return this;
    }
    public Integer getNumAdults() {
        return this.numAdults;
    }

    public TravelokaBookShrinkRequest setNumChildren(Integer numChildren) {
        this.numChildren = numChildren;
        return this;
    }
    public Integer getNumChildren() {
        return this.numChildren;
    }

    public TravelokaBookShrinkRequest setNumRooms(Integer numRooms) {
        this.numRooms = numRooms;
        return this;
    }
    public Integer getNumRooms() {
        return this.numRooms;
    }

    public TravelokaBookShrinkRequest setProviderHotelId(String providerHotelId) {
        this.providerHotelId = providerHotelId;
        return this;
    }
    public String getProviderHotelId() {
        return this.providerHotelId;
    }

    public TravelokaBookShrinkRequest setRoomSpecsShrink(String roomSpecsShrink) {
        this.roomSpecsShrink = roomSpecsShrink;
        return this;
    }
    public String getRoomSpecsShrink() {
        return this.roomSpecsShrink;
    }

    public TravelokaBookShrinkRequest setSpecialRequest(String specialRequest) {
        this.specialRequest = specialRequest;
        return this;
    }
    public String getSpecialRequest() {
        return this.specialRequest;
    }

    public TravelokaBookShrinkRequest setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
        return this;
    }
    public String getUniqueId() {
        return this.uniqueId;
    }

}
