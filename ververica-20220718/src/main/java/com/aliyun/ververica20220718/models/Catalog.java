// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class Catalog extends TeaModel {
    /**
     * <p>The catalog extension configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;:&quot;value&quot;}</p>
     */
    @NameInMap("extensionConf")
    public java.util.Map<String, String> extensionConf;

    /**
     * <p>The catalog name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>paimon-test</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The catalog configuration parameters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;:&quot;value&quot;}</p>
     */
    @NameInMap("properties")
    public java.util.Map<String, ?> properties;

    public static Catalog build(java.util.Map<String, ?> map) throws Exception {
        Catalog self = new Catalog();
        return TeaModel.build(map, self);
    }

    public Catalog setExtensionConf(java.util.Map<String, String> extensionConf) {
        this.extensionConf = extensionConf;
        return this;
    }
    public java.util.Map<String, String> getExtensionConf() {
        return this.extensionConf;
    }

    public Catalog setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public Catalog setProperties(java.util.Map<String, ?> properties) {
        this.properties = properties;
        return this;
    }
    public java.util.Map<String, ?> getProperties() {
        return this.properties;
    }

}
