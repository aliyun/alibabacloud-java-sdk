// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class UpdateTagsResponseBody extends TeaModel {
    /**
     * <p>The reserved field for the number of entries per page. Pagination is not required for updating tags, so this field may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The reserved token for the next page. Pagination is not required for updating tags, so this field may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAASLVeIxed4466E0LVmGkzwS6hJKd9DGVGMDRM6Lu****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4A15D31E-B38B-5F7F-8DC0-1C74408875AA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The response object for the tag update. The current API operation does not return the updated tag list. Use ListTags to query the tags.</p>
     */
    @NameInMap("Tag")
    public UpdateTagsResponseBodyTag tag;

    public static UpdateTagsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateTagsResponseBody self = new UpdateTagsResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateTagsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public UpdateTagsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public UpdateTagsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateTagsResponseBody setTag(UpdateTagsResponseBodyTag tag) {
        this.tag = tag;
        return this;
    }
    public UpdateTagsResponseBodyTag getTag() {
        return this.tag;
    }

    public static class UpdateTagsResponseBodyTag extends TeaModel {
        /**
         * <p>The reserved field for the tag name. This field may be empty if the current update is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Reviewed</p>
         */
        @NameInMap("Tag")
        public String tag;

        public static UpdateTagsResponseBodyTag build(java.util.Map<String, ?> map) throws Exception {
            UpdateTagsResponseBodyTag self = new UpdateTagsResponseBodyTag();
            return TeaModel.build(map, self);
        }

        public UpdateTagsResponseBodyTag setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

    }

}
