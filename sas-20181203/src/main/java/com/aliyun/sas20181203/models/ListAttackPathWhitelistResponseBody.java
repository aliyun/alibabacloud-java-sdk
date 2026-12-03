// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAttackPathWhitelistResponseBody extends TeaModel {
    /**
     * <p>The list of attack path whitelists.</p>
     */
    @NameInMap("AttackPathWhitelistList")
    public java.util.List<ListAttackPathWhitelistResponseBodyAttackPathWhitelistList> attackPathWhitelistList;

    /**
     * <p>The page information during paging in a paged query.</p>
     */
    @NameInMap("PageInfo")
    public ListAttackPathWhitelistResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>89AD16CC-97EE-50F3-9B12-9E28E5C8****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAttackPathWhitelistResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAttackPathWhitelistResponseBody self = new ListAttackPathWhitelistResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAttackPathWhitelistResponseBody setAttackPathWhitelistList(java.util.List<ListAttackPathWhitelistResponseBodyAttackPathWhitelistList> attackPathWhitelistList) {
        this.attackPathWhitelistList = attackPathWhitelistList;
        return this;
    }
    public java.util.List<ListAttackPathWhitelistResponseBodyAttackPathWhitelistList> getAttackPathWhitelistList() {
        return this.attackPathWhitelistList;
    }

    public ListAttackPathWhitelistResponseBody setPageInfo(ListAttackPathWhitelistResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListAttackPathWhitelistResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListAttackPathWhitelistResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAttackPathWhitelistResponseBodyAttackPathWhitelistList extends TeaModel {
        /**
         * <p>The ID of the attack path whitelist.</p>
         * 
         * <strong>example:</strong>
         * <p>apwl-b33dec0acf9b42aabde032d656c0****</p>
         */
        @NameInMap("AttackPathWhitelistId")
        public String attackPathWhitelistId;

        /**
         * <p>The timestamp of the last modification. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1731897750000</p>
         */
        @NameInMap("LastModifiedTimestamp")
        public Long lastModifiedTimestamp;

        /**
         * <p>The name of the path.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs_get_credential_by_create_login_profile</p>
         */
        @NameInMap("PathName")
        public String pathName;

        /**
         * <p>The type of the path.</p>
         * 
         * <strong>example:</strong>
         * <p>role_escalation</p>
         */
        @NameInMap("PathType")
        public String pathType;

        /**
         * <p>The remark.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The name of the whitelist.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("WhitelistName")
        public String whitelistName;

        /**
         * <p>The type of the whitelist.</p>
         * 
         * <strong>example:</strong>
         * <p>PART_ASSET</p>
         */
        @NameInMap("WhitelistType")
        public String whitelistType;

        public static ListAttackPathWhitelistResponseBodyAttackPathWhitelistList build(java.util.Map<String, ?> map) throws Exception {
            ListAttackPathWhitelistResponseBodyAttackPathWhitelistList self = new ListAttackPathWhitelistResponseBodyAttackPathWhitelistList();
            return TeaModel.build(map, self);
        }

        public ListAttackPathWhitelistResponseBodyAttackPathWhitelistList setAttackPathWhitelistId(String attackPathWhitelistId) {
            this.attackPathWhitelistId = attackPathWhitelistId;
            return this;
        }
        public String getAttackPathWhitelistId() {
            return this.attackPathWhitelistId;
        }

        public ListAttackPathWhitelistResponseBodyAttackPathWhitelistList setLastModifiedTimestamp(Long lastModifiedTimestamp) {
            this.lastModifiedTimestamp = lastModifiedTimestamp;
            return this;
        }
        public Long getLastModifiedTimestamp() {
            return this.lastModifiedTimestamp;
        }

        public ListAttackPathWhitelistResponseBodyAttackPathWhitelistList setPathName(String pathName) {
            this.pathName = pathName;
            return this;
        }
        public String getPathName() {
            return this.pathName;
        }

        public ListAttackPathWhitelistResponseBodyAttackPathWhitelistList setPathType(String pathType) {
            this.pathType = pathType;
            return this;
        }
        public String getPathType() {
            return this.pathType;
        }

        public ListAttackPathWhitelistResponseBodyAttackPathWhitelistList setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public ListAttackPathWhitelistResponseBodyAttackPathWhitelistList setWhitelistName(String whitelistName) {
            this.whitelistName = whitelistName;
            return this;
        }
        public String getWhitelistName() {
            return this.whitelistName;
        }

        public ListAttackPathWhitelistResponseBodyAttackPathWhitelistList setWhitelistType(String whitelistType) {
            this.whitelistType = whitelistType;
            return this;
        }
        public String getWhitelistType() {
            return this.whitelistType;
        }

    }

    public static class ListAttackPathWhitelistResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries displayed on the current page during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>49</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListAttackPathWhitelistResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListAttackPathWhitelistResponseBodyPageInfo self = new ListAttackPathWhitelistResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListAttackPathWhitelistResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListAttackPathWhitelistResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListAttackPathWhitelistResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListAttackPathWhitelistResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
