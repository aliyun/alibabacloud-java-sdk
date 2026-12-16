// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateDataSourceRequest extends TeaModel {
    /**
     * <p>The connection configuration of the data source. Pass a JSON string. You must specify the lowercase field name <code>envType</code> and set it to <code>Dev</code> for the development environment or <code>Prod</code> for the production environment. Specify other fields based on the data source type and connection mode. For more information, see <a href="https://www.alibabacloud.com/help/en/dataworks/developer-reference/data-source-connection-information-connectionproperties/">ConnectionProperties</a>.</p>
     * <p>This parameter is required.</p>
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
    public String connectionProperties;

    /**
     * <p>The connection configuration mode. Valid values vary based on the <code>Type</code> parameter. For example, MySQL supports <code>InstanceMode</code> and <code>UrlMode</code>. The example shows the instance mode for Hologres over the Internet.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>InstanceMode</p>
     */
    @NameInMap("ConnectionPropertiesMode")
    public String connectionPropertiesMode;

    /**
     * <p>The description of the data source. The description can be up to 3,000 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>this is a holo datasource</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the data source. The name can contain letters, digits, and underscores (_), and must start with a letter. It can be up to 60 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>demo_holo_datasource</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the DataWorks workspace. You can log on to the <a href="https://dataworks.console.aliyun.com/overview">DataWorks console</a> and go to the Workspace Management page to obtain the ID.</p>
     * <p>This parameter identifies the DataWorks workspace for the API call.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The type of the data source. More than 70 data source types are supported. For a list of data source types, see <a href="https://help.aliyun.com/document_detail/2852465.html">Data source types</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hologres</p>
     */
    @NameInMap("Type")
    public String type;

    public static CreateDataSourceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDataSourceRequest self = new CreateDataSourceRequest();
        return TeaModel.build(map, self);
    }

    public CreateDataSourceRequest setConnectionProperties(String connectionProperties) {
        this.connectionProperties = connectionProperties;
        return this;
    }
    public String getConnectionProperties() {
        return this.connectionProperties;
    }

    public CreateDataSourceRequest setConnectionPropertiesMode(String connectionPropertiesMode) {
        this.connectionPropertiesMode = connectionPropertiesMode;
        return this;
    }
    public String getConnectionPropertiesMode() {
        return this.connectionPropertiesMode;
    }

    public CreateDataSourceRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateDataSourceRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateDataSourceRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public CreateDataSourceRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
