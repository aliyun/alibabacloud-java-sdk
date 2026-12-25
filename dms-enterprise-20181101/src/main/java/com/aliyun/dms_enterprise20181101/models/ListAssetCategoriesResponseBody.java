// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListAssetCategoriesResponseBody extends TeaModel {
    /**
     * <p>The folder tree (up to 4 levels).</p>
     */
    @NameInMap("Data")
    public java.util.List<ListAssetCategoriesResponseBodyData> data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.</li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListAssetCategoriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAssetCategoriesResponseBody self = new ListAssetCategoriesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAssetCategoriesResponseBody setData(java.util.List<ListAssetCategoriesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListAssetCategoriesResponseBodyData> getData() {
        return this.data;
    }

    public ListAssetCategoriesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListAssetCategoriesResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ListAssetCategoriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAssetCategoriesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListAssetCategoriesResponseBodyDataChildrenChildrenChildren extends TeaModel {
        /**
         * <p>The level relative to the query starting point (starting from 1).</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Depth")
        public Integer depth;

        /**
         * <p>The folder description.</p>
         * 
         * <strong>example:</strong>
         * <p>tf-testacccn-hangzhou-name691-update</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The folder ID.</p>
         * 
         * <strong>example:</strong>
         * <p>526524</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The folder name.</p>
         * 
         * <strong>example:</strong>
         * <p>ai-popapi-test-idor-template</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The folder path from the query starting point.</p>
         * 
         * <strong>example:</strong>
         * <p>/</p>
         */
        @NameInMap("Path")
        public String path;

        public static ListAssetCategoriesResponseBodyDataChildrenChildrenChildren build(java.util.Map<String, ?> map) throws Exception {
            ListAssetCategoriesResponseBodyDataChildrenChildrenChildren self = new ListAssetCategoriesResponseBodyDataChildrenChildrenChildren();
            return TeaModel.build(map, self);
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildrenChildren setDepth(Integer depth) {
            this.depth = depth;
            return this;
        }
        public Integer getDepth() {
            return this.depth;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildrenChildren setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildrenChildren setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildrenChildren setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildrenChildren setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

    public static class ListAssetCategoriesResponseBodyDataChildrenChildren extends TeaModel {
        /**
         * <p>The list of subfolders.</p>
         */
        @NameInMap("Children")
        public java.util.List<ListAssetCategoriesResponseBodyDataChildrenChildrenChildren> children;

        /**
         * <p>The level relative to the query starting point (starting from 1).</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Depth")
        public Integer depth;

        /**
         * <p>The folder description.</p>
         * 
         * <strong>example:</strong>
         * <p>Downloading (round 1/2880)</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The folder ID.</p>
         * 
         * <strong>example:</strong>
         * <p>526523</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The folder name.</p>
         * 
         * <strong>example:</strong>
         * <p>Intelligent Decision Vehicle Control</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The folder path from the query starting point.</p>
         * 
         * <strong>example:</strong>
         * <p>${path}</p>
         */
        @NameInMap("Path")
        public String path;

        public static ListAssetCategoriesResponseBodyDataChildrenChildren build(java.util.Map<String, ?> map) throws Exception {
            ListAssetCategoriesResponseBodyDataChildrenChildren self = new ListAssetCategoriesResponseBodyDataChildrenChildren();
            return TeaModel.build(map, self);
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildren setChildren(java.util.List<ListAssetCategoriesResponseBodyDataChildrenChildrenChildren> children) {
            this.children = children;
            return this;
        }
        public java.util.List<ListAssetCategoriesResponseBodyDataChildrenChildrenChildren> getChildren() {
            return this.children;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildren setDepth(Integer depth) {
            this.depth = depth;
            return this;
        }
        public Integer getDepth() {
            return this.depth;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildren setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildren setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildren setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAssetCategoriesResponseBodyDataChildrenChildren setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

    public static class ListAssetCategoriesResponseBodyDataChildren extends TeaModel {
        /**
         * <p>The list of subfolders.</p>
         */
        @NameInMap("Children")
        public java.util.List<ListAssetCategoriesResponseBodyDataChildrenChildren> children;

        /**
         * <p>The level relative to the query starting point (starting from 1).</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Depth")
        public Integer depth;

        /**
         * <p>The folder description.</p>
         * 
         * <strong>example:</strong>
         * <p>tf-testacccn-hangzhou-name531</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The folder ID.</p>
         * 
         * <strong>example:</strong>
         * <p>526525</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The folder name.</p>
         * 
         * <strong>example:</strong>
         * <p>datasphere_dh_ods</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The folder path from the query starting point.</p>
         * 
         * <strong>example:</strong>
         * <p>bastionhost-cn-m7r1reel603</p>
         */
        @NameInMap("Path")
        public String path;

        public static ListAssetCategoriesResponseBodyDataChildren build(java.util.Map<String, ?> map) throws Exception {
            ListAssetCategoriesResponseBodyDataChildren self = new ListAssetCategoriesResponseBodyDataChildren();
            return TeaModel.build(map, self);
        }

        public ListAssetCategoriesResponseBodyDataChildren setChildren(java.util.List<ListAssetCategoriesResponseBodyDataChildrenChildren> children) {
            this.children = children;
            return this;
        }
        public java.util.List<ListAssetCategoriesResponseBodyDataChildrenChildren> getChildren() {
            return this.children;
        }

        public ListAssetCategoriesResponseBodyDataChildren setDepth(Integer depth) {
            this.depth = depth;
            return this;
        }
        public Integer getDepth() {
            return this.depth;
        }

        public ListAssetCategoriesResponseBodyDataChildren setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAssetCategoriesResponseBodyDataChildren setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAssetCategoriesResponseBodyDataChildren setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAssetCategoriesResponseBodyDataChildren setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

    public static class ListAssetCategoriesResponseBodyData extends TeaModel {
        /**
         * <p>The list of subfolders.</p>
         */
        @NameInMap("Children")
        public java.util.List<ListAssetCategoriesResponseBodyDataChildren> children;

        /**
         * <p>The level relative to the query starting point (starting from 1).</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Depth")
        public Integer depth;

        /**
         * <p>The folder description.</p>
         * 
         * <strong>example:</strong>
         * <p>Test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The folder ID.</p>
         * 
         * <strong>example:</strong>
         * <p>526524</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The folder name.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-xxxx</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The folder path from the query starting point.</p>
         * 
         * <strong>example:</strong>
         * <p>/sandbox-prod/b/4/3081</p>
         */
        @NameInMap("Path")
        public String path;

        public static ListAssetCategoriesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAssetCategoriesResponseBodyData self = new ListAssetCategoriesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAssetCategoriesResponseBodyData setChildren(java.util.List<ListAssetCategoriesResponseBodyDataChildren> children) {
            this.children = children;
            return this;
        }
        public java.util.List<ListAssetCategoriesResponseBodyDataChildren> getChildren() {
            return this.children;
        }

        public ListAssetCategoriesResponseBodyData setDepth(Integer depth) {
            this.depth = depth;
            return this;
        }
        public Integer getDepth() {
            return this.depth;
        }

        public ListAssetCategoriesResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListAssetCategoriesResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAssetCategoriesResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAssetCategoriesResponseBodyData setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

}
