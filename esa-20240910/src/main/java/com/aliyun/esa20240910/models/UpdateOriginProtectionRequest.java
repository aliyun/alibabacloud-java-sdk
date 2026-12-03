// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateOriginProtectionRequest extends TeaModel {
    /**
     * <p>Specifies whether to automatically enable the latest list of back-to-origin IP addresses.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("AutoConfirmIPList")
    public String autoConfirmIPList;

    /**
     * <p>Specifies whether to enable back-to-origin convergence. Valid values:</p>
     * <ul>
     * <li>on: Enables back-to-origin convergence.</li>
     * <li>off: Disables back-to-origin convergence.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("OriginConverge")
    public String originConverge;

    /**
     * <p>The site ID. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static UpdateOriginProtectionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateOriginProtectionRequest self = new UpdateOriginProtectionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateOriginProtectionRequest setAutoConfirmIPList(String autoConfirmIPList) {
        this.autoConfirmIPList = autoConfirmIPList;
        return this;
    }
    public String getAutoConfirmIPList() {
        return this.autoConfirmIPList;
    }

    public UpdateOriginProtectionRequest setOriginConverge(String originConverge) {
        this.originConverge = originConverge;
        return this;
    }
    public String getOriginConverge() {
        return this.originConverge;
    }

    public UpdateOriginProtectionRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

}
