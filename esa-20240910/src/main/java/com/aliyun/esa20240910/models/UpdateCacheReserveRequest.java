// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateCacheReserveRequest extends TeaModel {
    /**
     * <p>The ID of the cache reserve instance. The value is the instance identity returned after you purchase the cache reserve feature.</p>
     * <blockquote>
     * <p>You must specify this parameter when Enable is set to on. If this parameter is not specified, the operation returns the InvalidParameter.Configs fault, which indicates a configuration parameter fault.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cr_hk_123456789</p>
     */
    @NameInMap("CacheReserveInstanceId")
    public String cacheReserveInstanceId;

    /**
     * <p>Specifies whether to enable the feature. Valid values:</p>
     * <ul>
     * <li><strong>on</strong>: Enables the feature.</li>
     * <li><strong>off</strong>: shutdown.</li>
     * </ul>
     * <blockquote>
     * <p>You must explicitly specify the Enable parameter when you invoke this operation. If this parameter is not specified, the operation returns the InvalidParameter.Configs fault, which indicates a configuration parameter fault. shutdown (off) also requires the site plan to support the cache reserve feature. If the plan does not support this feature, the operation returns the FunctionQuotaCheckFailed fault, which indicates that the current plan does not support the restricted function.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("Enable")
    public String enable;

    /**
     * <p>The ID of the site. You can call the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation to obtain the site ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static UpdateCacheReserveRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCacheReserveRequest self = new UpdateCacheReserveRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCacheReserveRequest setCacheReserveInstanceId(String cacheReserveInstanceId) {
        this.cacheReserveInstanceId = cacheReserveInstanceId;
        return this;
    }
    public String getCacheReserveInstanceId() {
        return this.cacheReserveInstanceId;
    }

    public UpdateCacheReserveRequest setEnable(String enable) {
        this.enable = enable;
        return this;
    }
    public String getEnable() {
        return this.enable;
    }

    public UpdateCacheReserveRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

}
