// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListDataSourcesResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PagingInfo")
    public ListDataSourcesResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The request ID. You can use the ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>7BE1433F-6D55-5D86-9344-CA6F7DD19B13</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListDataSourcesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDataSourcesResponseBody self = new ListDataSourcesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDataSourcesResponseBody setPagingInfo(ListDataSourcesResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListDataSourcesResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListDataSourcesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource extends TeaModel {
        /**
         * <p>The detailed connection configuration of the data source, including the endpoint, access identity, and environment context. The environment type (envType) is a member property of this object. Valid values:</p>
         * <ul>
         * <li>Dev: development environment.</li>
         * <li>Prod: production environment.</li>
         * </ul>
         * <p>Data sources of different types have different property specifications in different configuration patterns (ConnectionPropertiesMode). For more information, see <a href="https://help.aliyun.com/document_detail/2852465.html">ConnectionProperties</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;envType&quot;: &quot;Dev&quot;,
         *   &quot;regionId&quot;: &quot;cn-beijing&quot;,
         *   &quot;instanceId&quot;: &quot;hgprecn-cn-x0r3oun4k001&quot;,
         *   &quot;database&quot;: &quot;testdb&quot;,
         *   &quot;securityProtocol&quot;: &quot;authTypeNone&quot;,
         *   &quot;authType&quot;: &quot;Executor&quot;
         * }</p>
         */
        @NameInMap("ConnectionProperties")
        public Object connectionProperties;

        /**
         * <p>The category in which the data source is added. Different types have different subtypes, which correspond to different parameter constraints. Examples:</p>
         * <ul>
         * <li>InstanceMode: instance mode.</li>
         * <li>UrlMode: connection string mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>InstanceMode</p>
         */
        @NameInMap("ConnectionPropertiesMode")
        public String connectionPropertiesMode;

        /**
         * <p>The time when the data source was created. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1648711113000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The ID of the user who created the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>1624387842781448</p>
         */
        @NameInMap("CreateUser")
        public String createUser;

        /**
         * <p>The description of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the data source, which is the unique identifier of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>16035</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The time when the data source was last modified. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1648711113000</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The ID of the user who last modified the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>1624387842781448</p>
         */
        @NameInMap("ModifyUser")
        public String modifyUser;

        /**
         * <p>The unique business key of the data source. For example, the format for Hologres is <code>${tenantOwnerId}:${regionId}:${type}:${instanceId}:${database}</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1107550004253538:cn-beijing:holo:hgprecn-cn-x0r3oun4k001:testdb</p>
         */
        @NameInMap("QualifiedName")
        public String qualifiedName;

        public static ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource build(java.util.Map<String, ?> map) throws Exception {
            ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource self = new ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource();
            return TeaModel.build(map, self);
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setConnectionProperties(Object connectionProperties) {
            this.connectionProperties = connectionProperties;
            return this;
        }
        public Object getConnectionProperties() {
            return this.connectionProperties;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setConnectionPropertiesMode(String connectionPropertiesMode) {
            this.connectionPropertiesMode = connectionPropertiesMode;
            return this;
        }
        public String getConnectionPropertiesMode() {
            return this.connectionPropertiesMode;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setCreateUser(String createUser) {
            this.createUser = createUser;
            return this;
        }
        public String getCreateUser() {
            return this.createUser;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setModifyUser(String modifyUser) {
            this.modifyUser = modifyUser;
            return this;
        }
        public String getModifyUser() {
            return this.modifyUser;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource setQualifiedName(String qualifiedName) {
            this.qualifiedName = qualifiedName;
            return this;
        }
        public String getQualifiedName() {
            return this.qualifiedName;
        }

    }

    public static class ListDataSourcesResponseBodyPagingInfoDataSources extends TeaModel {
        /**
         * <p>The data sources in each environment under the data source group. When you call the API operation to query details, update, or delete a data source, use the <code>Id</code> of the entry in the corresponding environment.</p>
         */
        @NameInMap("DataSource")
        public java.util.List<ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource> dataSource;

        /**
         * <p>The name of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The type of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>hologres</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListDataSourcesResponseBodyPagingInfoDataSources build(java.util.Map<String, ?> map) throws Exception {
            ListDataSourcesResponseBodyPagingInfoDataSources self = new ListDataSourcesResponseBodyPagingInfoDataSources();
            return TeaModel.build(map, self);
        }

        public ListDataSourcesResponseBodyPagingInfoDataSources setDataSource(java.util.List<ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource> dataSource) {
            this.dataSource = dataSource;
            return this;
        }
        public java.util.List<ListDataSourcesResponseBodyPagingInfoDataSourcesDataSource> getDataSource() {
            return this.dataSource;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSources setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListDataSourcesResponseBodyPagingInfoDataSources setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListDataSourcesResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The data sources. Each element is a data source group that contains the information about the data source in the development environment (if available) and the production environment.</p>
         */
        @NameInMap("DataSources")
        public java.util.List<ListDataSourcesResponseBodyPagingInfoDataSources> dataSources;

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>131</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        public static ListDataSourcesResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListDataSourcesResponseBodyPagingInfo self = new ListDataSourcesResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListDataSourcesResponseBodyPagingInfo setDataSources(java.util.List<ListDataSourcesResponseBodyPagingInfoDataSources> dataSources) {
            this.dataSources = dataSources;
            return this;
        }
        public java.util.List<ListDataSourcesResponseBodyPagingInfoDataSources> getDataSources() {
            return this.dataSources;
        }

        public ListDataSourcesResponseBodyPagingInfo setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListDataSourcesResponseBodyPagingInfo setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListDataSourcesResponseBodyPagingInfo setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
