// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetGitRepositoryLogResponseBody extends TeaModel {
    /**
     * <p>The log text segment.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("LogContent")
    public String logContent;

    /**
     * <p>The byte offset for the next read.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("NextOffset")
    public Long nextOffset;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of bytes of the current log.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalLength")
    public Long totalLength;

    public static GetGitRepositoryLogResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGitRepositoryLogResponseBody self = new GetGitRepositoryLogResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGitRepositoryLogResponseBody setLogContent(String logContent) {
        this.logContent = logContent;
        return this;
    }
    public String getLogContent() {
        return this.logContent;
    }

    public GetGitRepositoryLogResponseBody setNextOffset(Long nextOffset) {
        this.nextOffset = nextOffset;
        return this;
    }
    public Long getNextOffset() {
        return this.nextOffset;
    }

    public GetGitRepositoryLogResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetGitRepositoryLogResponseBody setTotalLength(Long totalLength) {
        this.totalLength = totalLength;
        return this;
    }
    public Long getTotalLength() {
        return this.totalLength;
    }

}
