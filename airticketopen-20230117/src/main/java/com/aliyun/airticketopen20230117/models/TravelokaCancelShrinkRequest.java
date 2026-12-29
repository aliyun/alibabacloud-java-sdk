// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaCancelShrinkRequest extends TeaModel {
    @NameInMap("hotelBooking")
    public String hotelBookingShrink;

    public static TravelokaCancelShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaCancelShrinkRequest self = new TravelokaCancelShrinkRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaCancelShrinkRequest setHotelBookingShrink(String hotelBookingShrink) {
        this.hotelBookingShrink = hotelBookingShrink;
        return this;
    }
    public String getHotelBookingShrink() {
        return this.hotelBookingShrink;
    }

}
