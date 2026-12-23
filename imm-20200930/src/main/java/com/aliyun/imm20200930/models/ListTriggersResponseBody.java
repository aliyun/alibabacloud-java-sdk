// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class ListTriggersResponseBody extends TeaModel {
    /**
     * <p>The pagination token.</p>
     * <p>If the total number of files exceeds the value of MaxResults, this token is used for pagination. The list of file information is returned in lexicographical order starting from NextToken.</p>
     * <p>Leave this parameter empty when you call this operation for the first time.</p>
     * 
     * <strong>example:</strong>
     * <p>MTIzNDU2Nzg6aW1tdGVzdDpleGFtcGxlYnVja2V0OmRhdGFzZXQwMDE6b3NzOi8vZXhhbXBsZWJ1Y2tldC9zYW1wbGVvYmplY3QxLmpwZw==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F480BFAF-E778-5079-93AD-1E4631******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of triggers.</p>
     */
    @NameInMap("Triggers")
    public java.util.List<DataIngestion> triggers;

    public static ListTriggersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTriggersResponseBody self = new ListTriggersResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTriggersResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTriggersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTriggersResponseBody setTriggers(java.util.List<DataIngestion> triggers) {
        this.triggers = triggers;
        return this;
    }
    public java.util.List<DataIngestion> getTriggers() {
        return this.triggers;
    }

}
