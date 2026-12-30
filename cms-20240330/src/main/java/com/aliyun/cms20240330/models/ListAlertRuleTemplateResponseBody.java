// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRuleTemplateResponseBody extends TeaModel {
    /**
     * <p>The list of alert rule templates.</p>
     */
    @NameInMap("data")
    public java.util.List<AlertRuleTemplate> data;

    /**
     * <p>The page size of the current response, which is the same as pageSize.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page in the paginated response. This parameter is empty if no next page exists. The current client does not use this token. Use pageNumber to turn pages.</p>
     * 
     * <strong>example:</strong>
     * <p>Mit2bmtzZGpodDQzby01dTQ5OHU2aGZkanMma2J2Z2ZqZXI=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>8bc1a7d0-8a4d-4769-b837-269085c329ae</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of templates that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListAlertRuleTemplateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRuleTemplateResponseBody self = new ListAlertRuleTemplateResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertRuleTemplateResponseBody setData(java.util.List<AlertRuleTemplate> data) {
        this.data = data;
        return this;
    }
    public java.util.List<AlertRuleTemplate> getData() {
        return this.data;
    }

    public ListAlertRuleTemplateResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertRuleTemplateResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertRuleTemplateResponseBody setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListAlertRuleTemplateResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListAlertRuleTemplateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAlertRuleTemplateResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

}
