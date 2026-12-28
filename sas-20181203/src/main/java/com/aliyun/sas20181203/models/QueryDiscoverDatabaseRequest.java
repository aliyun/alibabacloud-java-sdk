// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class QueryDiscoverDatabaseRequest extends TeaModel {
    /**
     * <p>The identifier of the scan task.</p>
     * <blockquote>
     * <p>You can call the <a href="~~StartDiscoverDatabaseTask~~">StartDiscoverDatabaseTask</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>If this parameter is not provided, the response returns only RequestId and does not return TaskProgress. To query the task progress, call StartDiscoverDatabaseTask to obtain CreateMark and then pass it in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>7f7b051f-7d1c-46da-b253-a03f3a27****</p>
     */
    @NameInMap("CreateMark")
    public String createMark;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static QueryDiscoverDatabaseRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryDiscoverDatabaseRequest self = new QueryDiscoverDatabaseRequest();
        return TeaModel.build(map, self);
    }

    public QueryDiscoverDatabaseRequest setCreateMark(String createMark) {
        this.createMark = createMark;
        return this;
    }
    public String getCreateMark() {
        return this.createMark;
    }

    public QueryDiscoverDatabaseRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
