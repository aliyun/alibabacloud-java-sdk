// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListOptimizeTasksRequest extends TeaModel {
    /**
     * <p>Specifies whether to query only tasks with active runs. If you set this parameter to true, only optimization tasks with queued or running instances are returned, including instances that are being published or automatically applied. If this parameter is omitted, tasks are not filtered by run status. The value false is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("hasActiveRun")
    public Boolean hasActiveRun;

    /**
     * <p>The maximum number of entries to return. Default value: 20. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The prefix of the task name used for exact match. The match is case-sensitive and supports up to 128 characters. Underscores and percent signs are matched as literal characters. If this parameter is omitted, no filtering is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>opt_my_project_</p>
     */
    @NameInMap("namePrefix")
    public String namePrefix;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>MTIzNDU2Nzg5MA==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The task status used to filter results.</p>
     * 
     * <strong>example:</strong>
     * <p>Enabled</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The task type used to filter results.</p>
     * 
     * <strong>example:</strong>
     * <p>EfficiencyAnalysis</p>
     */
    @NameInMap("type")
    public String type;

    public static ListOptimizeTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListOptimizeTasksRequest self = new ListOptimizeTasksRequest();
        return TeaModel.build(map, self);
    }

    public ListOptimizeTasksRequest setHasActiveRun(Boolean hasActiveRun) {
        this.hasActiveRun = hasActiveRun;
        return this;
    }
    public Boolean getHasActiveRun() {
        return this.hasActiveRun;
    }

    public ListOptimizeTasksRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListOptimizeTasksRequest setNamePrefix(String namePrefix) {
        this.namePrefix = namePrefix;
        return this;
    }
    public String getNamePrefix() {
        return this.namePrefix;
    }

    public ListOptimizeTasksRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListOptimizeTasksRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListOptimizeTasksRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
