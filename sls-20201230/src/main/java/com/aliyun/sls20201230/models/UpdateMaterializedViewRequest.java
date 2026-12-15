// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateMaterializedViewRequest extends TeaModel {
    /**
     * <p>The aggregation interval for the results of the materialized view, in minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("aggIntervalMins")
    public Integer aggIntervalMins;

    /**
     * <p>Specifies whether to enable the materialized view.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enable")
    public Boolean enable;

    /**
     * <p>The original SQL query statement executed by the materialized view.</p>
     * 
     * <strong>example:</strong>
     * <ul>
     * <li>| select count(*) from log</li>
     * </ul>
     */
    @NameInMap("originalSql")
    public String originalSql;

    /**
     * <p>The retention period, in days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("ttl")
    public Integer ttl;

    public static UpdateMaterializedViewRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateMaterializedViewRequest self = new UpdateMaterializedViewRequest();
        return TeaModel.build(map, self);
    }

    public UpdateMaterializedViewRequest setAggIntervalMins(Integer aggIntervalMins) {
        this.aggIntervalMins = aggIntervalMins;
        return this;
    }
    public Integer getAggIntervalMins() {
        return this.aggIntervalMins;
    }

    public UpdateMaterializedViewRequest setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

    public UpdateMaterializedViewRequest setOriginalSql(String originalSql) {
        this.originalSql = originalSql;
        return this;
    }
    public String getOriginalSql() {
        return this.originalSql;
    }

    public UpdateMaterializedViewRequest setTtl(Integer ttl) {
        this.ttl = ttl;
        return this;
    }
    public Integer getTtl() {
        return this.ttl;
    }

}
