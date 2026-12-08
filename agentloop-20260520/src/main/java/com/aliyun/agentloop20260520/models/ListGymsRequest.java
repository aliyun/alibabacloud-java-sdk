// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListGymsRequest extends TeaModel {
    /**
     * <p>The desired O&amp;M state used for filtering. Valid values: active, draining, and disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("desiredState")
    public String desiredState;

    /**
     * <p>The keyword used to match the displayName or gymId. Maximum length: 64 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Q&amp;A</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of training gyms to return per page. Valid values: 1 to 100. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token returned from the previous request. Omit this parameter for the first request.</p>
     * 
     * <strong>example:</strong>
     * <p>MTIzNDU2Nzg5MA==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The running status used for filtering. The value is case-insensitive. Valid values: pending, online, degraded, and offline.</p>
     * 
     * <strong>example:</strong>
     * <p>online</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The type of the training gym used for filtering. Currently, only local_gym is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>local_gym</p>
     */
    @NameInMap("type")
    public String type;

    public static ListGymsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListGymsRequest self = new ListGymsRequest();
        return TeaModel.build(map, self);
    }

    public ListGymsRequest setDesiredState(String desiredState) {
        this.desiredState = desiredState;
        return this;
    }
    public String getDesiredState() {
        return this.desiredState;
    }

    public ListGymsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListGymsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListGymsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListGymsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListGymsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
