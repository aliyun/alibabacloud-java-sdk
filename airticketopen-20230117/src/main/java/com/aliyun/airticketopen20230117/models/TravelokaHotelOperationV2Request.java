// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaHotelOperationV2Request extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>[&quot;ID&quot;,&quot;CN&quot;]</p>
     */
    @NameInMap("countryISOs")
    public java.util.List<String> countryISOs;

    /**
     * <strong>example:</strong>
     * <p>[&quot;property&quot;,&quot;rooms&quot;]</p>
     */
    @NameInMap("fields")
    public java.util.List<String> fields;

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
    public java.util.List<String> providerHotelIds;

    /**
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("to")
    public String to;

    public static TravelokaHotelOperationV2Request build(java.util.Map<String, ?> map) throws Exception {
        TravelokaHotelOperationV2Request self = new TravelokaHotelOperationV2Request();
        return TeaModel.build(map, self);
    }

    public TravelokaHotelOperationV2Request setCountryISOs(java.util.List<String> countryISOs) {
        this.countryISOs = countryISOs;
        return this;
    }
    public java.util.List<String> getCountryISOs() {
        return this.countryISOs;
    }

    public TravelokaHotelOperationV2Request setFields(java.util.List<String> fields) {
        this.fields = fields;
        return this;
    }
    public java.util.List<String> getFields() {
        return this.fields;
    }

    public TravelokaHotelOperationV2Request setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public TravelokaHotelOperationV2Request setLastUpdateTime(String lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
        return this;
    }
    public String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public TravelokaHotelOperationV2Request setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public TravelokaHotelOperationV2Request setProviderHotelIds(java.util.List<String> providerHotelIds) {
        this.providerHotelIds = providerHotelIds;
        return this;
    }
    public java.util.List<String> getProviderHotelIds() {
        return this.providerHotelIds;
    }

    public TravelokaHotelOperationV2Request setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

}
