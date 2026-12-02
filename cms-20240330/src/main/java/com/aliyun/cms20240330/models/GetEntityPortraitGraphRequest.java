// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitGraphRequest extends TeaModel {
    /**
     * <p>Returns only facts within a single cognitive dimension. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
     * 
     * <strong>example:</strong>
     * <p>infrastructure</p>
     */
    @NameInMap("dimension")
    public String dimension;

    /**
     * <p>The fact type. Valid values: world, experience, and observation.</p>
     * 
     * <strong>example:</strong>
     * <p>world</p>
     */
    @NameInMap("factType")
    public String factType;

    /**
     * <p>The maximum number of fact nodes to return. Default value: 1000. Maximum value: 1000. Edges exist only between the returned nodes. Pagination by using offset is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("limit")
    public Integer limit;

    /**
     * <p>Filters the results by fact text.</p>
     * 
     * <strong>example:</strong>
     * <p>Node pool</p>
     */
    @NameInMap("q")
    public String q;

    public static GetEntityPortraitGraphRequest build(java.util.Map<String, ?> map) throws Exception {
        GetEntityPortraitGraphRequest self = new GetEntityPortraitGraphRequest();
        return TeaModel.build(map, self);
    }

    public GetEntityPortraitGraphRequest setDimension(String dimension) {
        this.dimension = dimension;
        return this;
    }
    public String getDimension() {
        return this.dimension;
    }

    public GetEntityPortraitGraphRequest setFactType(String factType) {
        this.factType = factType;
        return this;
    }
    public String getFactType() {
        return this.factType;
    }

    public GetEntityPortraitGraphRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public GetEntityPortraitGraphRequest setQ(String q) {
        this.q = q;
        return this;
    }
    public String getQ() {
        return this.q;
    }

}
