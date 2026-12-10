// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DisableActiveMetricRuleRequest extends TeaModel {
    /**
     * <p>The name of the Alibaba Cloud service that supports one-click alert rules. Valid values:</p>
     * <ul>
     * <li>ecs: cloud server.</li>
     * <li>rds: ApsaraDB RDS.</li>
     * <li>slb: load balancing.</li>
     * <li>redis_standard: open-source Redis standard architecture.</li>
     * <li>redis_sharding: open-source Redis cluster architecture.</li>
     * <li>redis_splitrw: open-source Redis read/write splitting architecture.</li>
     * <li>mongodb: ApsaraDB for MongoDB (replica set).</li>
     * <li>mongodb_sharding: ApsaraDB for MongoDB (sharded cluster).</li>
     * <li>hbase: ApsaraDB for HBase.</li>
     * <li>elasticsearch: Elasticsearch.</li>
     * <li>opensearch: OpenSearch.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("Product")
    public String product;

    @NameInMap("RegionId")
    public String regionId;

    public static DisableActiveMetricRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        DisableActiveMetricRuleRequest self = new DisableActiveMetricRuleRequest();
        return TeaModel.build(map, self);
    }

    public DisableActiveMetricRuleRequest setProduct(String product) {
        this.product = product;
        return this;
    }
    public String getProduct() {
        return this.product;
    }

    public DisableActiveMetricRuleRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
