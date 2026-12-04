// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class PageQueryProjectUserInfoResponseBody extends TeaModel {
    /**
     * <p>The project members and pagination information returned based on the filter conditions.</p>
     */
    @NameInMap("data")
    public PageQueryProjectUserInfoResponseBodyData data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_ARGUMENT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>projectName cannot be empty</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code returned for an error response. The example indicates a parameter validation failure.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request. You can use the request ID to query logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static PageQueryProjectUserInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PageQueryProjectUserInfoResponseBody self = new PageQueryProjectUserInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public PageQueryProjectUserInfoResponseBody setData(PageQueryProjectUserInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public PageQueryProjectUserInfoResponseBodyData getData() {
        return this.data;
    }

    public PageQueryProjectUserInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public PageQueryProjectUserInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public PageQueryProjectUserInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public PageQueryProjectUserInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList extends TeaModel {
        /**
         * <p>The account type. sub indicates a RAM user, customer indicates an Alibaba Cloud account, and AssumedRoleUser indicates a temporary role identity.</p>
         * 
         * <strong>example:</strong>
         * <p>sub</p>
         */
        @NameInMap("accountType")
        public String accountType;

        /**
         * <p>The display name in the user profile. This field may not be returned if the profile is unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The user ID of the project member.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name of the user in the project.</p>
         * 
         * <strong>example:</strong>
         * <p>RAM$example_account:example_user</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The project security level returned in the current list. If not set, 0 is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("securityLevel")
        public Integer securityLevel;

        public static PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList build(java.util.Map<String, ?> map) throws Exception {
            PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList self = new PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList();
            return TeaModel.build(map, self);
        }

        public PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList setSecurityLevel(Integer securityLevel) {
            this.securityLevel = securityLevel;
            return this;
        }
        public Integer getSecurityLevel() {
            return this.securityLevel;
        }

    }

    public static class PageQueryProjectUserInfoResponseBodyData extends TeaModel {
        /**
         * <p>The page number of the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries per page requested.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Long pageSize;

        /**
         * <p>The list of members on the current page.</p>
         */
        @NameInMap("projectUserInfoList")
        public java.util.List<PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList> projectUserInfoList;

        /**
         * <p>The total number of members that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        public static PageQueryProjectUserInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            PageQueryProjectUserInfoResponseBodyData self = new PageQueryProjectUserInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public PageQueryProjectUserInfoResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public PageQueryProjectUserInfoResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public PageQueryProjectUserInfoResponseBodyData setProjectUserInfoList(java.util.List<PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList> projectUserInfoList) {
            this.projectUserInfoList = projectUserInfoList;
            return this;
        }
        public java.util.List<PageQueryProjectUserInfoResponseBodyDataProjectUserInfoList> getProjectUserInfoList() {
            return this.projectUserInfoList;
        }

        public PageQueryProjectUserInfoResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
