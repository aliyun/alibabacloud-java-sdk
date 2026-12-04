// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class ModifyInstanceRequest extends TeaModel {
    /**
     * <p>The maximum concurrency of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Concurrency")
    public Long concurrency;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>Description</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12f407b22cbe4890ac595f09985848d5</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The instance name.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample resource</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Specifies whether to enable subscription sharing at the current level. This setting is independent of the hybrid sharing setting, and valid script values are controlled by the corresponding setting of the parent instance. If this parameter is not specified, the value remains unchanged. An explicit value of false takes effect.</p>
     */
    @NameInMap("SharedConcurrencyEnabled")
    public Boolean sharedConcurrencyEnabled;

    /**
     * <p>Specifies whether to enable hybrid sharing at the current level. This setting takes effect only for HYBRID, and valid script values are controlled by the corresponding setting of the parent instance. If this parameter is not specified, the value remains unchanged. An explicit value of false takes effect.</p>
     */
    @NameInMap("SharedHybridConcurrencyEnabled")
    public Boolean sharedHybridConcurrencyEnabled;

    public static ModifyInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyInstanceRequest self = new ModifyInstanceRequest();
        return TeaModel.build(map, self);
    }

    public ModifyInstanceRequest setConcurrency(Long concurrency) {
        this.concurrency = concurrency;
        return this;
    }
    public Long getConcurrency() {
        return this.concurrency;
    }

    public ModifyInstanceRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModifyInstanceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyInstanceRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyInstanceRequest setSharedConcurrencyEnabled(Boolean sharedConcurrencyEnabled) {
        this.sharedConcurrencyEnabled = sharedConcurrencyEnabled;
        return this;
    }
    public Boolean getSharedConcurrencyEnabled() {
        return this.sharedConcurrencyEnabled;
    }

    public ModifyInstanceRequest setSharedHybridConcurrencyEnabled(Boolean sharedHybridConcurrencyEnabled) {
        this.sharedHybridConcurrencyEnabled = sharedHybridConcurrencyEnabled;
        return this;
    }
    public Boolean getSharedHybridConcurrencyEnabled() {
        return this.sharedHybridConcurrencyEnabled;
    }

}
