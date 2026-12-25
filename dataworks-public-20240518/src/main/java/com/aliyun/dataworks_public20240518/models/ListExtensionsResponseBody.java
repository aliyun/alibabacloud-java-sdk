// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListExtensionsResponseBody extends TeaModel {
    /**
     * <p>The paginated results of custom extensions.</p>
     */
    @NameInMap("PagingInfo")
    public ListExtensionsResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The unique identifier of the request. Provide this value when you troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>4BFA702A-9F6B-4ACF-81B5-0E6EF10EE821</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListExtensionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListExtensionsResponseBody self = new ListExtensionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListExtensionsResponseBody setPagingInfo(ListExtensionsResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListExtensionsResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListExtensionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListExtensionsResponseBodyPagingInfoExtensionsBindEventList extends TeaModel {
        /**
         * <p>The code of the extension point event. You can use this value as the EventCode parameter for ListEnabledExtensionsForProject.</p>
         * 
         * <strong>example:</strong>
         * <p>commit-file</p>
         */
        @NameInMap("EventCode")
        public String eventCode;

        /**
         * <p>The name of the extension point event.</p>
         * 
         * <strong>example:</strong>
         * <p>Pre-submission event for a file</p>
         */
        @NameInMap("EventName")
        public String eventName;

        public static ListExtensionsResponseBodyPagingInfoExtensionsBindEventList build(java.util.Map<String, ?> map) throws Exception {
            ListExtensionsResponseBodyPagingInfoExtensionsBindEventList self = new ListExtensionsResponseBodyPagingInfoExtensionsBindEventList();
            return TeaModel.build(map, self);
        }

        public ListExtensionsResponseBodyPagingInfoExtensionsBindEventList setEventCode(String eventCode) {
            this.eventCode = eventCode;
            return this;
        }
        public String getEventCode() {
            return this.eventCode;
        }

        public ListExtensionsResponseBodyPagingInfoExtensionsBindEventList setEventName(String eventName) {
            this.eventName = eventName;
            return this;
        }
        public String getEventName() {
            return this.eventName;
        }

    }

    public static class ListExtensionsResponseBodyPagingInfoExtensions extends TeaModel {
        /**
         * <p>The list of extension point events bound to the extension.</p>
         */
        @NameInMap("BindEventList")
        public java.util.List<ListExtensionsResponseBodyPagingInfoExtensionsBindEventList> bindEventList;

        /**
         * <p>The unique code of the extension. You can use this code to query details or enable and disable the extension in a workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>a12bc3456789426e9f013ab456789def</p>
         */
        @NameInMap("ExtensionCode")
        public String extensionCode;

        /**
         * <p>The description of the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>Check whether the code meets team specifications before submitting an SQL file</p>
         */
        @NameInMap("ExtensionDesc")
        public String extensionDesc;

        /**
         * <p>The name of the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL submission specification check</p>
         */
        @NameInMap("ExtensionName")
        public String extensionName;

        /**
         * <p>The user ID of the extension owner.</p>
         * 
         * <strong>example:</strong>
         * <p>21323672****5500</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The status of the extension. Valid values:</p>
         * <ul>
         * <li>0: testing.</li>
         * <li>1: online.</li>
         * <li>2: disabled.</li>
         * <li>3: invalid.</li>
         * <li>4: pending approval.</li>
         * <li>5: approved.</li>
         * <li>6: rejected.
         * To check whether the extension is enabled in a workspace, call the ListEnabledExtensionsForProject operation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Integer status;

        public static ListExtensionsResponseBodyPagingInfoExtensions build(java.util.Map<String, ?> map) throws Exception {
            ListExtensionsResponseBodyPagingInfoExtensions self = new ListExtensionsResponseBodyPagingInfoExtensions();
            return TeaModel.build(map, self);
        }

        public ListExtensionsResponseBodyPagingInfoExtensions setBindEventList(java.util.List<ListExtensionsResponseBodyPagingInfoExtensionsBindEventList> bindEventList) {
            this.bindEventList = bindEventList;
            return this;
        }
        public java.util.List<ListExtensionsResponseBodyPagingInfoExtensionsBindEventList> getBindEventList() {
            return this.bindEventList;
        }

        public ListExtensionsResponseBodyPagingInfoExtensions setExtensionCode(String extensionCode) {
            this.extensionCode = extensionCode;
            return this;
        }
        public String getExtensionCode() {
            return this.extensionCode;
        }

        public ListExtensionsResponseBodyPagingInfoExtensions setExtensionDesc(String extensionDesc) {
            this.extensionDesc = extensionDesc;
            return this;
        }
        public String getExtensionDesc() {
            return this.extensionDesc;
        }

        public ListExtensionsResponseBodyPagingInfoExtensions setExtensionName(String extensionName) {
            this.extensionName = extensionName;
            return this;
        }
        public String getExtensionName() {
            return this.extensionName;
        }

        public ListExtensionsResponseBodyPagingInfoExtensions setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListExtensionsResponseBodyPagingInfoExtensions setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

    }

    public static class ListExtensionsResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The list of custom extensions on the current page. An empty array is returned if the page number exceeds the total number of pages.</p>
         */
        @NameInMap("Extensions")
        public java.util.List<ListExtensionsResponseBodyPagingInfoExtensions> extensions;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Integer pageNumber;

        /**
         * <p>The maximum number of records returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of custom extensions that meet the query conditions across all pages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListExtensionsResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListExtensionsResponseBodyPagingInfo self = new ListExtensionsResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListExtensionsResponseBodyPagingInfo setExtensions(java.util.List<ListExtensionsResponseBodyPagingInfoExtensions> extensions) {
            this.extensions = extensions;
            return this;
        }
        public java.util.List<ListExtensionsResponseBodyPagingInfoExtensions> getExtensions() {
            return this.extensions;
        }

        public ListExtensionsResponseBodyPagingInfo setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListExtensionsResponseBodyPagingInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListExtensionsResponseBodyPagingInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
