// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.smc20190601.models;

import com.aliyun.tea.*;

public class ListAccessTokensResponseBody extends TeaModel {
    @NameInMap("AccessTokens")
    public ListAccessTokensResponseBodyAccessTokens accessTokens;

    /**
     * <p>The number of entries per page. Valid values:</p>
     * <ul>
     * <li>10</li>
     * <li>20</li>
     * <li>50</li>
     * </ul>
     * <p>Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>E2DA3097-79B9-53AE-B0DF-281DC54F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of migration sources.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListAccessTokensResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAccessTokensResponseBody self = new ListAccessTokensResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAccessTokensResponseBody setAccessTokens(ListAccessTokensResponseBodyAccessTokens accessTokens) {
        this.accessTokens = accessTokens;
        return this;
    }
    public ListAccessTokensResponseBodyAccessTokens getAccessTokens() {
        return this.accessTokens;
    }

    public ListAccessTokensResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAccessTokensResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAccessTokensResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAccessTokensResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAccessTokensResponseBodyAccessTokensAccessToken extends TeaModel {
        @NameInMap("AccessTokenId")
        public String accessTokenId;

        @NameInMap("Count")
        public String count;

        @NameInMap("CreationTime")
        public String creationTime;

        @NameInMap("Description")
        public String description;

        @NameInMap("Name")
        public String name;

        @NameInMap("RegisteredCount")
        public String registeredCount;

        @NameInMap("Status")
        public String status;

        @NameInMap("TimeToLiveInDays")
        public String timeToLiveInDays;

        public static ListAccessTokensResponseBodyAccessTokensAccessToken build(java.util.Map<String, ?> map) throws Exception {
            ListAccessTokensResponseBodyAccessTokensAccessToken self = new ListAccessTokensResponseBodyAccessTokensAccessToken();
            return TeaModel.build(map, self);
        }

        public ListAccessTokensResponseBodyAccessTokensAccessToken setAccessTokenId(String accessTokenId) {
            this.accessTokenId = accessTokenId;
            return this;
        }
        public String getAccessTokenId() {
            return this.accessTokenId;
        }

        public ListAccessTokensResponseBodyAccessTokensAccessToken setCount(String count) {
            this.count = count;
            return this;
        }
        public String getCount() {
            return this.count;
        }

        public ListAccessTokensResponseBodyAccessTokensAccessToken setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public ListAccessTokensResponseBodyAccessTokensAccessToken setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAccessTokensResponseBodyAccessTokensAccessToken setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAccessTokensResponseBodyAccessTokensAccessToken setRegisteredCount(String registeredCount) {
            this.registeredCount = registeredCount;
            return this;
        }
        public String getRegisteredCount() {
            return this.registeredCount;
        }

        public ListAccessTokensResponseBodyAccessTokensAccessToken setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListAccessTokensResponseBodyAccessTokensAccessToken setTimeToLiveInDays(String timeToLiveInDays) {
            this.timeToLiveInDays = timeToLiveInDays;
            return this;
        }
        public String getTimeToLiveInDays() {
            return this.timeToLiveInDays;
        }

    }

    public static class ListAccessTokensResponseBodyAccessTokens extends TeaModel {
        @NameInMap("AccessToken")
        public java.util.List<ListAccessTokensResponseBodyAccessTokensAccessToken> accessToken;

        public static ListAccessTokensResponseBodyAccessTokens build(java.util.Map<String, ?> map) throws Exception {
            ListAccessTokensResponseBodyAccessTokens self = new ListAccessTokensResponseBodyAccessTokens();
            return TeaModel.build(map, self);
        }

        public ListAccessTokensResponseBodyAccessTokens setAccessToken(java.util.List<ListAccessTokensResponseBodyAccessTokensAccessToken> accessToken) {
            this.accessToken = accessToken;
            return this;
        }
        public java.util.List<ListAccessTokensResponseBodyAccessTokensAccessToken> getAccessToken() {
            return this.accessToken;
        }

    }

}
