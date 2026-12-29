// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaHotelOperationV2ShrinkRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>[&quot;ID&quot;,&quot;CN&quot;]</p>
     */
    @NameInMap("countryISOs")
    public String countryISOsShrink;

    /**
     * <strong>example:</strong>
     * <p>[&quot;property&quot;,&quot;rooms&quot;]</p>
     */
    @NameInMap("fields")
    public String fieldsShrink;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <strong>example:</strong>
     * <p>2026-10-19T00:00:00.000Z</p>
     */
    @NameInMap("lastUpdateTime")
    public String lastUpdateTime;

    /**
     * <strong>example:</strong>
     * <p>en_US</p>
     */
    @NameInMap("locale")
    public String locale;

    /**
     * <strong>example:</strong>
     * <p>[&quot;H001&quot;,&quot;H002&quot;]</p>
     */
    @NameInMap("providerHotelIds")
    public String providerHotelIdsShrink;

    /**
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("to")
    public String to;

    public static TravelokaHotelOperationV2ShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        TravelokaHotelOperationV2ShrinkRequest self = new TravelokaHotelOperationV2ShrinkRequest();
        return TeaModel.build(map, self);
    }

    public TravelokaHotelOperationV2ShrinkRequest setCountryISOsShrink(String countryISOsShrink) {
        this.countryISOsShrink = countryISOsShrink;
        return this;
    }
    public String getCountryISOsShrink() {
        return this.countryISOsShrink;
    }

    public TravelokaHotelOperationV2ShrinkRequest setFieldsShrink(String fieldsShrink) {
        this.fieldsShrink = fieldsShrink;
        return this;
    }
    public String getFieldsShrink() {
        return this.fieldsShrink;
    }

    public TravelokaHotelOperationV2ShrinkRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public TravelokaHotelOperationV2ShrinkRequest setLastUpdateTime(String lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
        return this;
    }
    public String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public TravelokaHotelOperationV2ShrinkRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public TravelokaHotelOperationV2ShrinkRequest setProviderHotelIdsShrink(String providerHotelIdsShrink) {
        this.providerHotelIdsShrink = providerHotelIdsShrink;
        return this;
    }
    public String getProviderHotelIdsShrink() {
        return this.providerHotelIdsShrink;
    }

    public TravelokaHotelOperationV2ShrinkRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

}
