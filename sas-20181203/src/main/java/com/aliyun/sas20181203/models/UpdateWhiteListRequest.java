// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateWhiteListRequest extends TeaModel {
    /**
     * <p>The ID of the image registry. You can call the <a href="~~PageImageRegistry~~">PageImageRegistry</a> operation to retrieve the value of this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>19882</p>
     */
    @NameInMap("RegistryId")
    public Long registryId;

    /**
     * <p>The whitelist. If you specify multiple IP addresses to be added to the whitelist, separate them with semicolons (;). You can specify up to 20 IP addresses. Each entry supports a single IPv4 address or a CIDR block. Only the /8, /16, and /24 subnet masks are supported. If you use commas (,) as separators, the validation fails and an IllegalParameter error (HTTP 400, error code -101) is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.XXX.XXX;192.180.XXX.XXX</p>
     */
    @NameInMap("WhiteList")
    public String whiteList;

    public static UpdateWhiteListRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateWhiteListRequest self = new UpdateWhiteListRequest();
        return TeaModel.build(map, self);
    }

    public UpdateWhiteListRequest setRegistryId(Long registryId) {
        this.registryId = registryId;
        return this;
    }
    public Long getRegistryId() {
        return this.registryId;
    }

    public UpdateWhiteListRequest setWhiteList(String whiteList) {
        this.whiteList = whiteList;
        return this;
    }
    public String getWhiteList() {
        return this.whiteList;
    }

}
