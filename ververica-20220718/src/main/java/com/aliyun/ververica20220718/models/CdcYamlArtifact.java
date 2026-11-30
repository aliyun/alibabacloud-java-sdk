// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class CdcYamlArtifact extends TeaModel {
    /**
     * <p>The full URL paths of additional dependency files.</p>
     */
    @NameInMap("additionalDependencies")
    public java.util.List<String> additionalDependencies;

    /**
     * <p>The code for the data ingestion job.</p>
     * 
     * <strong>example:</strong>
     * <p>source:
     *   type: mysql
     *   name: MySQL Source
     *   host: localhost
     *   port: 3306
     *   username: admin
     *   password: <yourPassword>
     *   tables: mydb.orders
     * sink:
     *   type: paimon
     *   name: Paimon Sink
     *   catalog.properties.metastore: filesystem
     *   catalog.properties.warehouse: /path/warehouse</p>
     */
    @NameInMap("cdcYaml")
    public String cdcYaml;

    public static CdcYamlArtifact build(java.util.Map<String, ?> map) throws Exception {
        CdcYamlArtifact self = new CdcYamlArtifact();
        return TeaModel.build(map, self);
    }

    public CdcYamlArtifact setAdditionalDependencies(java.util.List<String> additionalDependencies) {
        this.additionalDependencies = additionalDependencies;
        return this;
    }
    public java.util.List<String> getAdditionalDependencies() {
        return this.additionalDependencies;
    }

    public CdcYamlArtifact setCdcYaml(String cdcYaml) {
        this.cdcYaml = cdcYaml;
        return this;
    }
    public String getCdcYaml() {
        return this.cdcYaml;
    }

}
