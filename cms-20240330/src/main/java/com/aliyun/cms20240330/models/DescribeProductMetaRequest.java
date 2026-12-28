// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeProductMetaRequest extends TeaModel {
    /**
     * <p>The language of the description text for metrics and system events. Set this parameter to zh to prefer Chinese, or set it to en to prefer English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("aliyunLang")
    public String aliyunLang;

    /**
     * <p>The product specification category code of the metric used to filter Alibaba Cloud services. The match is case-insensitive.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("category")
    public String category;

    /**
     * <p>The maximum number of products to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The metric namespace used to filter Alibaba Cloud services. The match is case-insensitive.</p>
     * 
     * <strong>example:</strong>
     * <p>acs_ecs_dashboard</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>The pagination token used to query the next page. Leave this parameter empty for the first query. To query the next page, pass the nextToken value from the previous response as is and keep the filter conditions unchanged. Asterisks in the example indicate masked characters.</p>
     * 
     * <strong>example:</strong>
     * <p>0a1b************************************************************************c2d3</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The product code used to filter Alibaba Cloud services. The match is case-insensitive.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("productCode")
    public String productCode;

    public static DescribeProductMetaRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeProductMetaRequest self = new DescribeProductMetaRequest();
        return TeaModel.build(map, self);
    }

    public DescribeProductMetaRequest setAliyunLang(String aliyunLang) {
        this.aliyunLang = aliyunLang;
        return this;
    }
    public String getAliyunLang() {
        return this.aliyunLang;
    }

    public DescribeProductMetaRequest setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public DescribeProductMetaRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeProductMetaRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public DescribeProductMetaRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeProductMetaRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

}
