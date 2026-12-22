// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class UpdateIspFlushCacheInstanceConfigRequest extends TeaModel {
    /**
     * <p>The ID of the cache refresh instance to modify.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>instance-123</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The new name of the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>updated-name</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The language of the response. Valid values: zh: Chinese, en: English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static UpdateIspFlushCacheInstanceConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateIspFlushCacheInstanceConfigRequest self = new UpdateIspFlushCacheInstanceConfigRequest();
        return TeaModel.build(map, self);
    }

    public UpdateIspFlushCacheInstanceConfigRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public UpdateIspFlushCacheInstanceConfigRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public UpdateIspFlushCacheInstanceConfigRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
