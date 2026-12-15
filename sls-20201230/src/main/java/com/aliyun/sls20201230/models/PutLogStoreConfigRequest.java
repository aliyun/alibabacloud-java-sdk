// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class PutLogStoreConfigRequest extends TeaModel {
    /**
     * <p>The header keys used to extract the source IP address when writing to the Logstore. The order of the keys is sensitive, but the case is insensitive. After configuration, you must enable the appendMeta feature of the Logstore to record the source public IP address for the configuration to take effect. The IP address is extracted from the request headers based on the configured keys and added to the log tags.</p>
     */
    @NameInMap("clientIpHeaders")
    public java.util.List<String> clientIpHeaders;

    public static PutLogStoreConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        PutLogStoreConfigRequest self = new PutLogStoreConfigRequest();
        return TeaModel.build(map, self);
    }

    public PutLogStoreConfigRequest setClientIpHeaders(java.util.List<String> clientIpHeaders) {
        this.clientIpHeaders = clientIpHeaders;
        return this;
    }
    public java.util.List<String> getClientIpHeaders() {
        return this.clientIpHeaders;
    }

}
