// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414;

import com.aliyun.tea.*;
import com.aliyun.dms20250414.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Dms";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("dms", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
    }


    public String getEndpoint(String productId, String regionId, String endpointRule, String network, String suffix, java.util.Map<String, String> endpointMap, String endpoint) throws Exception {
        if (!com.aliyun.teautil.Common.empty(endpoint)) {
            return endpoint;
        }

        if (!com.aliyun.teautil.Common.isUnset(endpointMap) && !com.aliyun.teautil.Common.empty(endpointMap.get(regionId))) {
            return endpointMap.get(regionId);
        }

        return com.aliyun.endpointutil.Client.getEndpointRules(productId, regionId, endpointRule, network, suffix);
    }

    /**
     * <b>description</b> :
     * <p>Enter the connection and authentication information for the data source. The connection is automatically tested before saving. If the test succeeds, the data source is created and metadata synchronization starts.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a data source that can be accessed by the Agent data gateway.</p>
     * 
     * @param request AddAgenticDataSourceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddAgenticDataSourceResponse
     */
    public AddAgenticDataSourceResponse addAgenticDataSourceWithOptions(AddAgenticDataSourceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adbSparkResourceGroup)) {
            query.put("AdbSparkResourceGroup", request.adbSparkResourceGroup);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alias)) {
            query.put("Alias", request.alias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authAccount)) {
            query.put("AuthAccount", request.authAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authPassword)) {
            query.put("AuthPassword", request.authPassword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authType)) {
            query.put("AuthType", request.authType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.catalogName)) {
            query.put("CatalogName", request.catalogName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createMode)) {
            query.put("CreateMode", request.createMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbType)) {
            query.put("DbType", request.dbType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.envType)) {
            query.put("EnvType", request.envType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.host)) {
            query.put("Host", request.host);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceResourceId)) {
            query.put("InstanceResourceId", request.instanceResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceSource)) {
            query.put("InstanceSource", request.instanceSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kmsSecret)) {
            query.put("KmsSecret", request.kmsSecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyId)) {
            query.put("PolicyId", request.policyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.port)) {
            query.put("Port", request.port);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleArn)) {
            query.put("RoleArn", request.roleArn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            query.put("Schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.snowflakeRole)) {
            query.put("SnowflakeRole", request.snowflakeRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.snowflakeWarehouse)) {
            query.put("SnowflakeWarehouse", request.snowflakeWarehouse);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.syncAlias)) {
            query.put("SyncAlias", request.syncAlias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useSsl)) {
            query.put("UseSsl", request.useSsl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vSwitchId)) {
            query.put("VSwitchId", request.vSwitchId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("VpcId", request.vpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneId)) {
            query.put("ZoneId", request.zoneId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddAgenticDataSource"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddAgenticDataSourceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Enter the connection and authentication information for the data source. The connection is automatically tested before saving. If the test succeeds, the data source is created and metadata synchronization starts.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates a data source that can be accessed by the Agent data gateway.</p>
     * 
     * @param request AddAgenticDataSourceRequest
     * @return AddAgenticDataSourceResponse
     */
    public AddAgenticDataSourceResponse addAgenticDataSource(AddAgenticDataSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addAgenticDataSourceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds a memory entry to a DataAgent.</p>
     * 
     * @param request AddDataAgentMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddDataAgentMemoryResponse
     */
    public AddDataAgentMemoryResponse addDataAgentMemoryWithOptions(AddDataAgentMemoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromId)) {
            query.put("FromId", request.fromId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.label)) {
            query.put("Label", request.label);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memFrom)) {
            query.put("MemFrom", request.memFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionUuid)) {
            query.put("SessionUuid", request.sessionUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddDataAgentMemory"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddDataAgentMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds a memory entry to a DataAgent.</p>
     * 
     * @param request AddDataAgentMemoryRequest
     * @return AddDataAgentMemoryResponse
     */
    public AddDataAgentMemoryResponse addDataAgentMemory(AddDataAgentMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addDataAgentMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Adds a user to a specified workspace.</p>
     * 
     * @param request AddUserToDataAgentWorkspaceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddUserToDataAgentWorkspaceResponse
     */
    public AddUserToDataAgentWorkspaceResponse addUserToDataAgentWorkspaceWithOptions(AddUserToDataAgentWorkspaceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memberId)) {
            query.put("MemberId", request.memberId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleName)) {
            query.put("RoleName", request.roleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddUserToDataAgentWorkspace"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddUserToDataAgentWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Adds a user to a specified workspace.</p>
     * 
     * @param request AddUserToDataAgentWorkspaceRequest
     * @return AddUserToDataAgentWorkspaceResponse
     */
    public AddUserToDataAgentWorkspaceResponse addUserToDataAgentWorkspace(AddUserToDataAgentWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addUserToDataAgentWorkspaceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>CheckDataAgentMemoryConfig - Queries the memory generation and usage configuration of a DataAgent.</p>
     * 
     * @param request CheckDataAgentMemoryConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckDataAgentMemoryConfigResponse
     */
    public CheckDataAgentMemoryConfigResponse checkDataAgentMemoryConfigWithOptions(CheckDataAgentMemoryConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckDataAgentMemoryConfig"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckDataAgentMemoryConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>CheckDataAgentMemoryConfig - Queries the memory generation and usage configuration of a DataAgent.</p>
     * 
     * @param request CheckDataAgentMemoryConfigRequest
     * @return CheckDataAgentMemoryConfigResponse
     */
    public CheckDataAgentMemoryConfigResponse checkDataAgentMemoryConfig(CheckDataAgentMemoryConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkDataAgentMemoryConfigWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Configure the airflow\.cfg file for DMS Airflow.</p>
     * 
     * <b>summary</b> : 
     * <p>Update an Airflow instance\&quot;s custom configuration</p>
     * 
     * @param tmpReq ConfigAirflowRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ConfigAirflowResponse
     */
    public ConfigAirflowResponse configAirflowWithOptions(ConfigAirflowRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ConfigAirflowShrinkRequest request = new ConfigAirflowShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.customAirflowCfg)) {
            request.customAirflowCfgShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.customAirflowCfg, "CustomAirflowCfg", "simple");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.airflowId)) {
            query.put("AirflowId", request.airflowId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customAirflowCfgShrink)) {
            query.put("CustomAirflowCfg", request.customAirflowCfgShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ConfigAirflow"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ConfigAirflowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Configure the airflow\.cfg file for DMS Airflow.</p>
     * 
     * <b>summary</b> : 
     * <p>Update an Airflow instance\&quot;s custom configuration</p>
     * 
     * @param request ConfigAirflowRequest
     * @return ConfigAirflowResponse
     */
    public ConfigAirflowResponse configAirflow(ConfigAirflowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.configAirflowWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Configures memory generation and usage for a DataAgent.</p>
     * 
     * @param request ConfigDataAgentMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ConfigDataAgentMemoryResponse
     */
    public ConfigDataAgentMemoryResponse configDataAgentMemoryWithOptions(ConfigDataAgentMemoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            query.put("Enabled", request.enabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recallEnabled)) {
            query.put("RecallEnabled", request.recallEnabled);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ConfigDataAgentMemory"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ConfigDataAgentMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Configures memory generation and usage for a DataAgent.</p>
     * 
     * @param request ConfigDataAgentMemoryRequest
     * @return ConfigDataAgentMemoryResponse
     */
    public ConfigDataAgentMemoryResponse configDataAgentMemory(ConfigDataAgentMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.configDataAgentMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a Database Gateway agent identity.</p>
     * 
     * @param request CreateAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAgentResponse
     */
    public CreateAgentResponse createAgentWithOptions(CreateAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentName)) {
            query.put("AgentName", request.agentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expireAfterSeconds)) {
            query.put("ExpireAfterSeconds", request.expireAfterSeconds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAgent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a Database Gateway agent identity.</p>
     * 
     * @param request CreateAgentRequest
     * @return CreateAgentResponse
     */
    public CreateAgentResponse createAgent(CreateAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAgentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>The credential is used to execute SQL statements through the data gateway (OneQuery) and can be restricted to the instance level or the database level.
     * Fixed properties of the credential:</p>
     * <ul>
     * <li>Validity period: 10 minutes after creation.</li>
     * <li>Maximum number of connections: 500.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a temporary credential for an agent to execute SQL statements.</p>
     * 
     * @param request CreateAgenticSqlExecuteCredentialRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAgenticSqlExecuteCredentialResponse
     */
    public CreateAgenticSqlExecuteCredentialResponse createAgenticSqlExecuteCredentialWithOptions(CreateAgenticSqlExecuteCredentialRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogName)) {
            query.put("CatalogName", request.catalogName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.qualifiedName)) {
            query.put("QualifiedName", request.qualifiedName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAgenticSqlExecuteCredential"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAgenticSqlExecuteCredentialResponse());
    }

    /**
     * <b>description</b> :
     * <p>The credential is used to execute SQL statements through the data gateway (OneQuery) and can be restricted to the instance level or the database level.
     * Fixed properties of the credential:</p>
     * <ul>
     * <li>Validity period: 10 minutes after creation.</li>
     * <li>Maximum number of connections: 500.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a temporary credential for an agent to execute SQL statements.</p>
     * 
     * @param request CreateAgenticSqlExecuteCredentialRequest
     * @return CreateAgenticSqlExecuteCredentialResponse
     */
    public CreateAgenticSqlExecuteCredentialResponse createAgenticSqlExecuteCredential(CreateAgenticSqlExecuteCredentialRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAgenticSqlExecuteCredentialWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an Airflow instance in a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an Airflow instance in a workspace.</p>
     * 
     * @param tmpReq CreateAirflowRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAirflowResponse
     */
    public CreateAirflowResponse createAirflowWithOptions(CreateAirflowRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateAirflowShrinkRequest request = new CreateAirflowShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.dataMountInfoList)) {
            request.dataMountInfoListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.dataMountInfoList, "DataMountInfoList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.airflowName)) {
            query.put("AirflowName", request.airflowName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.airflowVersion)) {
            query.put("AirflowVersion", request.airflowVersion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appSpec)) {
            query.put("AppSpec", request.appSpec);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dagsDir)) {
            query.put("DagsDir", request.dagsDir);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataMountInfoListShrink)) {
            query.put("DataMountInfoList", request.dataMountInfoListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableLineage)) {
            query.put("EnableLineage", request.enableLineage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableServerless)) {
            query.put("EnableServerless", request.enableServerless);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gracefulShutdownTimeout)) {
            query.put("GracefulShutdownTimeout", request.gracefulShutdownTimeout);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lineageReplicas)) {
            query.put("LineageReplicas", request.lineageReplicas);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lineageSpec)) {
            query.put("LineageSpec", request.lineageSpec);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketName)) {
            query.put("OssBucketName", request.ossBucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossPath)) {
            query.put("OssPath", request.ossPath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginsDir)) {
            query.put("PluginsDir", request.pluginsDir);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requirementFile)) {
            query.put("RequirementFile", request.requirementFile);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityGroupId)) {
            query.put("SecurityGroupId", request.securityGroupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startupFile)) {
            query.put("StartupFile", request.startupFile);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vSwitchId)) {
            query.put("VSwitchId", request.vSwitchId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("VpcId", request.vpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workerServerlessReplicas)) {
            query.put("WorkerServerlessReplicas", request.workerServerlessReplicas);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneId)) {
            query.put("ZoneId", request.zoneId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAirflow"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAirflowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an Airflow instance in a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Creates an Airflow instance in a workspace.</p>
     * 
     * @param request CreateAirflowRequest
     * @return CreateAirflowResponse
     */
    public CreateAirflowResponse createAirflow(CreateAirflowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAirflowWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains logon credentials for an Airflow instance hosted by Data Management Service (DMS). Use the returned token and host endpoint to construct a logon URL for the Airflow web UI.</p>
     * 
     * @param request CreateAirflowLoginTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateAirflowLoginTokenResponse
     */
    public CreateAirflowLoginTokenResponse createAirflowLoginTokenWithOptions(CreateAirflowLoginTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.airflowId)) {
            query.put("AirflowId", request.airflowId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateAirflowLoginToken"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateAirflowLoginTokenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains logon credentials for an Airflow instance hosted by Data Management Service (DMS). Use the returned token and host endpoint to construct a logon URL for the Airflow web UI.</p>
     * 
     * @param request CreateAirflowLoginTokenRequest
     * @return CreateAirflowLoginTokenResponse
     */
    public CreateAirflowLoginTokenResponse createAirflowLoginToken(CreateAirflowLoginTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createAirflowLoginTokenWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a custom agent in a personal space or workspace.</p>
     * 
     * @param tmpReq CreateCustomAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCustomAgentResponse
     */
    public CreateCustomAgentResponse createCustomAgentWithOptions(CreateCustomAgentRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateCustomAgentShrinkRequest request = new CreateCustomAgentShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.callbackConfig)) {
            request.callbackConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.callbackConfig, "CallbackConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.executionConfig)) {
            request.executionConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.executionConfig, "ExecutionConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.knowledgeConfigList)) {
            request.knowledgeConfigListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.knowledgeConfigList, "KnowledgeConfigList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.knowledgeSemanticConfigList)) {
            request.knowledgeSemanticConfigListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.knowledgeSemanticConfigList, "KnowledgeSemanticConfigList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ontologyConfigList)) {
            request.ontologyConfigListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ontologyConfigList, "OntologyConfigList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.recommendQuestionList)) {
            request.recommendQuestionListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.recommendQuestionList, "RecommendQuestionList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.scheduleTaskConfig)) {
            request.scheduleTaskConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.scheduleTaskConfig, "ScheduleTaskConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.userSpecifiedSkillList)) {
            request.userSpecifiedSkillListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.userSpecifiedSkillList, "UserSpecifiedSkillList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callbackConfigShrink)) {
            query.put("CallbackConfig", request.callbackConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createFrom)) {
            query.put("CreateFrom", request.createFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataJson)) {
            query.put("DataJson", request.dataJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executionConfigShrink)) {
            query.put("ExecutionConfig", request.executionConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instruction)) {
            query.put("Instruction", request.instruction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledge)) {
            query.put("Knowledge", request.knowledge);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeConfigListShrink)) {
            query.put("KnowledgeConfigList", request.knowledgeConfigListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeSemanticConfigListShrink)) {
            query.put("KnowledgeSemanticConfigList", request.knowledgeSemanticConfigListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ontologyConfigListShrink)) {
            query.put("OntologyConfigList", request.ontologyConfigListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recommendQuestionListShrink)) {
            query.put("RecommendQuestionList", request.recommendQuestionListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.relatedSessionId)) {
            query.put("RelatedSessionId", request.relatedSessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleTaskConfigShrink)) {
            query.put("ScheduleTaskConfig", request.scheduleTaskConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.textReportConfig)) {
            query.put("TextReportConfig", request.textReportConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userSpecifiedSkillListShrink)) {
            query.put("UserSpecifiedSkillList", request.userSpecifiedSkillListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webReportConfig)) {
            query.put("WebReportConfig", request.webReportConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webReportTheme)) {
            query.put("WebReportTheme", request.webReportTheme);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCustomAgent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCustomAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a custom agent in a personal space or workspace.</p>
     * 
     * @param request CreateCustomAgentRequest
     * @return CreateCustomAgentResponse
     */
    public CreateCustomAgentResponse createCustomAgent(CreateCustomAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createCustomAgentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an accuracy test instance.</p>
     * 
     * @param request CreateDataAgentAccuracyTestRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataAgentAccuracyTestResponse
     */
    public CreateDataAgentAccuracyTestResponse createDataAgentAccuracyTestWithOptions(CreateDataAgentAccuracyTestRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customAgentId)) {
            query.put("CustomAgentId", request.customAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataset)) {
            query.put("Dataset", request.dataset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasource)) {
            query.put("Datasource", request.datasource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.desc)) {
            query.put("Desc", request.desc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluationPrompt)) {
            query.put("EvaluationPrompt", request.evaluationPrompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileId)) {
            query.put("FileId", request.fileId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("Language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxConcurrent)) {
            query.put("MaxConcurrent", request.maxConcurrent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mode)) {
            query.put("Mode", request.mode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.needDelete)) {
            query.put("NeedDelete", request.needDelete);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataAgentAccuracyTest"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataAgentAccuracyTestResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an accuracy test instance.</p>
     * 
     * @param request CreateDataAgentAccuracyTestRequest
     * @return CreateDataAgentAccuracyTestResponse
     */
    public CreateDataAgentAccuracyTestResponse createDataAgentAccuracyTest(CreateDataAgentAccuracyTestRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataAgentAccuracyTestWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates feedback for a DataAgent.</p>
     * 
     * @param request CreateDataAgentFeedbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataAgentFeedbackResponse
     */
    public CreateDataAgentFeedbackResponse createDataAgentFeedbackWithOptions(CreateDataAgentFeedbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.feedbackContent)) {
            query.put("FeedbackContent", request.feedbackContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.feedbackType)) {
            query.put("FeedbackType", request.feedbackType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.likeValue)) {
            query.put("LikeValue", request.likeValue);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetId)) {
            query.put("TargetId", request.targetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetType)) {
            query.put("TargetType", request.targetType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataAgentFeedback"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataAgentFeedbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates feedback for a DataAgent.</p>
     * 
     * @param request CreateDataAgentFeedbackRequest
     * @return CreateDataAgentFeedbackResponse
     */
    public CreateDataAgentFeedbackResponse createDataAgentFeedback(CreateDataAgentFeedbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataAgentFeedbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a DataAgent knowledge base. The knowledge base creator has read and write permissions. Other workspace members have permission to use it.</p>
     * 
     * @param request CreateDataAgentKnowledgeBaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataAgentKnowledgeBaseResponse
     */
    public CreateDataAgentKnowledgeBaseResponse createDataAgentKnowledgeBaseWithOptions(CreateDataAgentKnowledgeBaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromKbUuid)) {
            query.put("FromKbUuid", request.fromKbUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataAgentKnowledgeBase"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataAgentKnowledgeBaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a DataAgent knowledge base. The knowledge base creator has read and write permissions. Other workspace members have permission to use it.</p>
     * 
     * @param request CreateDataAgentKnowledgeBaseRequest
     * @return CreateDataAgentKnowledgeBaseResponse
     */
    public CreateDataAgentKnowledgeBaseResponse createDataAgentKnowledgeBase(CreateDataAgentKnowledgeBaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataAgentKnowledgeBaseWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a DataAgent session.</p>
     * 
     * @param tmpReq CreateDataAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataAgentSessionResponse
     */
    public CreateDataAgentSessionResponse createDataAgentSessionWithOptions(CreateDataAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateDataAgentSessionShrinkRequest request = new CreateDataAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sessionConfig)) {
            request.sessionConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sessionConfig, "SessionConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.file)) {
            query.put("File", request.file);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionConfigShrink)) {
            query.put("SessionConfig", request.sessionConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataAgentSession"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataAgentSessionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a DataAgent session.</p>
     * 
     * @param request CreateDataAgentSessionRequest
     * @return CreateDataAgentSessionResponse
     */
    public CreateDataAgentSessionResponse createDataAgentSession(CreateDataAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates and registers a DataAgent skill.</p>
     * 
     * @param request CreateDataAgentSkillMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataAgentSkillMetaResponse
     */
    public CreateDataAgentSkillMetaResponse createDataAgentSkillMetaWithOptions(CreateDataAgentSkillMetaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillId)) {
            query.put("SkillId", request.skillId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillName)) {
            query.put("SkillName", request.skillName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uploadLocation)) {
            query.put("UploadLocation", request.uploadLocation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataAgentSkillMeta"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataAgentSkillMetaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates and registers a DataAgent skill.</p>
     * 
     * @param request CreateDataAgentSkillMetaRequest
     * @return CreateDataAgentSkillMetaResponse
     */
    public CreateDataAgentSkillMetaResponse createDataAgentSkillMeta(CreateDataAgentSkillMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataAgentSkillMetaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a DataAgent theme.</p>
     * 
     * @param request CreateDataAgentThemeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataAgentThemeResponse
     */
    public CreateDataAgentThemeResponse createDataAgentThemeWithOptions(CreateDataAgentThemeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("Category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileFrom)) {
            query.put("FileFrom", request.fileFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.themeId)) {
            query.put("ThemeId", request.themeId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.themeName)) {
            query.put("ThemeName", request.themeName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.themeType)) {
            query.put("ThemeType", request.themeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataAgentTheme"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataAgentThemeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a DataAgent theme.</p>
     * 
     * @param request CreateDataAgentThemeRequest
     * @return CreateDataAgentThemeResponse
     */
    public CreateDataAgentThemeResponse createDataAgentTheme(CreateDataAgentThemeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataAgentThemeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a DataAgent collaborative workspace.</p>
     * 
     * @param request CreateDataAgentWorkspaceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDataAgentWorkspaceResponse
     */
    public CreateDataAgentWorkspaceResponse createDataAgentWorkspaceWithOptions(CreateDataAgentWorkspaceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            query.put("Config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isSessionShareEnabled)) {
            query.put("IsSessionShareEnabled", request.isSessionShareEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceDesc)) {
            query.put("WorkspaceDesc", request.workspaceDesc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceName)) {
            query.put("WorkspaceName", request.workspaceName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDataAgentWorkspace"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDataAgentWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a DataAgent collaborative workspace.</p>
     * 
     * @param request CreateDataAgentWorkspaceRequest
     * @return CreateDataAgentWorkspaceResponse
     */
    public CreateDataAgentWorkspaceResponse createDataAgentWorkspace(CreateDataAgentWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createDataAgentWorkspaceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an SQL template.</p>
     * 
     * @param request CreateOneMetaSqlTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateOneMetaSqlTemplateResponse
     */
    public CreateOneMetaSqlTemplateResponse createOneMetaSqlTemplateWithOptions(CreateOneMetaSqlTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expr)) {
            query.put("Expr", request.expr);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("Source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sqlParams)) {
            query.put("SqlParams", request.sqlParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateOneMetaSqlTemplate"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateOneMetaSqlTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an SQL template.</p>
     * 
     * @param request CreateOneMetaSqlTemplateRequest
     * @return CreateOneMetaSqlTemplateResponse
     */
    public CreateOneMetaSqlTemplateResponse createOneMetaSqlTemplate(CreateOneMetaSqlTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createOneMetaSqlTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>After deletion, the data source can no longer establish connections and cannot be recovered by calling the enable API operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a data source and its associated metadata catalog.</p>
     * 
     * @param request DeleteAgenticDataSourceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAgenticDataSourceResponse
     */
    public DeleteAgenticDataSourceResponse deleteAgenticDataSourceWithOptions(DeleteAgenticDataSourceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceUuid)) {
            query.put("DataSourceUuid", request.dataSourceUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAgenticDataSource"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAgenticDataSourceResponse());
    }

    /**
     * <b>description</b> :
     * <p>After deletion, the data source can no longer establish connections and cannot be recovered by calling the enable API operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a data source and its associated metadata catalog.</p>
     * 
     * @param request DeleteAgenticDataSourceRequest
     * @return DeleteAgenticDataSourceResponse
     */
    public DeleteAgenticDataSourceResponse deleteAgenticDataSource(DeleteAgenticDataSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAgenticDataSourceWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>After deletion, no new connections can be established for this data source, and it cannot be recovered by calling the enable operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an asynchronous deletion request for a VPC endpoint and returns the acceptance result.</p>
     * 
     * @param request DeleteAgenticVpcEndpointRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAgenticVpcEndpointResponse
     */
    public DeleteAgenticVpcEndpointResponse deleteAgenticVpcEndpointWithOptions(DeleteAgenticVpcEndpointRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endpointId)) {
            query.put("EndpointId", request.endpointId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAgenticVpcEndpoint"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAgenticVpcEndpointResponse());
    }

    /**
     * <b>description</b> :
     * <p>After deletion, no new connections can be established for this data source, and it cannot be recovered by calling the enable operation.</p>
     * 
     * <b>summary</b> : 
     * <p>Submits an asynchronous deletion request for a VPC endpoint and returns the acceptance result.</p>
     * 
     * @param request DeleteAgenticVpcEndpointRequest
     * @return DeleteAgenticVpcEndpointResponse
     */
    public DeleteAgenticVpcEndpointResponse deleteAgenticVpcEndpoint(DeleteAgenticVpcEndpointRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAgenticVpcEndpointWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an Airflow instance.</p>
     * 
     * @param request DeleteAirflowRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteAirflowResponse
     */
    public DeleteAirflowResponse deleteAirflowWithOptions(DeleteAirflowRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.airflowId)) {
            query.put("AirflowId", request.airflowId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteAirflow"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteAirflowResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an Airflow instance.</p>
     * 
     * @param request DeleteAirflowRequest
     * @return DeleteAirflowResponse
     */
    public DeleteAirflowResponse deleteAirflow(DeleteAirflowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteAirflowWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Delete a custom agent in your personal workspace or a shared workspace. Note: Only custom agents that are newly created or offline can be deleted.</p>
     * 
     * @param request DeleteCustomAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteCustomAgentResponse
     */
    public DeleteCustomAgentResponse deleteCustomAgentWithOptions(DeleteCustomAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customAgentId)) {
            query.put("CustomAgentId", request.customAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteCustomAgent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteCustomAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Delete a custom agent in your personal workspace or a shared workspace. Note: Only custom agents that are newly created or offline can be deleted.</p>
     * 
     * @param request DeleteCustomAgentRequest
     * @return DeleteCustomAgentResponse
     */
    public DeleteCustomAgentResponse deleteCustomAgent(DeleteCustomAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteCustomAgentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Releases a DataAgent seat.</p>
     * 
     * @param request DeleteDataAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataAgentResponse
     */
    public DeleteDataAgentResponse deleteDataAgentWithOptions(DeleteDataAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataAgent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Releases a DataAgent seat.</p>
     * 
     * @param request DeleteDataAgentRequest
     * @return DeleteDataAgentResponse
     */
    public DeleteDataAgentResponse deleteDataAgent(DeleteDataAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataAgentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deletes an accuracy test item.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an accuracy test configuration item.</p>
     * 
     * @param request DeleteDataAgentAccuracyTestRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataAgentAccuracyTestResponse
     */
    public DeleteDataAgentAccuracyTestResponse deleteDataAgentAccuracyTestWithOptions(DeleteDataAgentAccuracyTestRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestInsId)) {
            query.put("AccuracyTestInsId", request.accuracyTestInsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataAgentAccuracyTest"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataAgentAccuracyTestResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deletes an accuracy test item.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes an accuracy test configuration item.</p>
     * 
     * @param request DeleteDataAgentAccuracyTestRequest
     * @return DeleteDataAgentAccuracyTestResponse
     */
    public DeleteDataAgentAccuracyTestResponse deleteDataAgentAccuracyTest(DeleteDataAgentAccuracyTestRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataAgentAccuracyTestWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a DataAgent knowledge base.</p>
     * 
     * @param request DeleteDataAgentKnowledgeBaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataAgentKnowledgeBaseResponse
     */
    public DeleteDataAgentKnowledgeBaseResponse deleteDataAgentKnowledgeBaseWithOptions(DeleteDataAgentKnowledgeBaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            query.put("KbUuid", request.kbUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataAgentKnowledgeBase"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataAgentKnowledgeBaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a DataAgent knowledge base.</p>
     * 
     * @param request DeleteDataAgentKnowledgeBaseRequest
     * @return DeleteDataAgentKnowledgeBaseResponse
     */
    public DeleteDataAgentKnowledgeBaseResponse deleteDataAgentKnowledgeBase(DeleteDataAgentKnowledgeBaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataAgentKnowledgeBaseWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes MCP Servers from a specified workspace.</p>
     * 
     * @param tmpReq DeleteDataAgentMcpRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataAgentMcpResponse
     */
    public DeleteDataAgentMcpResponse deleteDataAgentMcpWithOptions(DeleteDataAgentMcpRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteDataAgentMcpShrinkRequest request = new DeleteDataAgentMcpShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.mcpServerIds)) {
            request.mcpServerIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.mcpServerIds, "McpServerIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mcpServerIdsShrink)) {
            query.put("McpServerIds", request.mcpServerIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataAgentMcp"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataAgentMcpResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes MCP Servers from a specified workspace.</p>
     * 
     * @param request DeleteDataAgentMcpRequest
     * @return DeleteDataAgentMcpResponse
     */
    public DeleteDataAgentMcpResponse deleteDataAgentMcp(DeleteDataAgentMcpRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataAgentMcpWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes the memory of a DataAgent.</p>
     * 
     * @param request DeleteDataAgentMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataAgentMemoryResponse
     */
    public DeleteDataAgentMemoryResponse deleteDataAgentMemoryWithOptions(DeleteDataAgentMemoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataAgentMemory"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataAgentMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes the memory of a DataAgent.</p>
     * 
     * @param request DeleteDataAgentMemoryRequest
     * @return DeleteDataAgentMemoryResponse
     */
    public DeleteDataAgentMemoryResponse deleteDataAgentMemory(DeleteDataAgentMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataAgentMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a DataAgent skill.</p>
     * 
     * @param request DeleteDataAgentSkillMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataAgentSkillMetaResponse
     */
    public DeleteDataAgentSkillMetaResponse deleteDataAgentSkillMetaWithOptions(DeleteDataAgentSkillMetaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.skillId)) {
            query.put("SkillId", request.skillId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataAgentSkillMeta"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataAgentSkillMetaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a DataAgent skill.</p>
     * 
     * @param request DeleteDataAgentSkillMetaRequest
     * @return DeleteDataAgentSkillMetaResponse
     */
    public DeleteDataAgentSkillMetaResponse deleteDataAgentSkillMeta(DeleteDataAgentSkillMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataAgentSkillMetaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a DataAgent workspace.</p>
     * 
     * @param request DeleteDataAgentWorkspaceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDataAgentWorkspaceResponse
     */
    public DeleteDataAgentWorkspaceResponse deleteDataAgentWorkspaceWithOptions(DeleteDataAgentWorkspaceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDataAgentWorkspace"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDataAgentWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a DataAgent workspace.</p>
     * 
     * @param request DeleteDataAgentWorkspaceRequest
     * @return DeleteDataAgentWorkspaceResponse
     */
    public DeleteDataAgentWorkspaceResponse deleteDataAgentWorkspace(DeleteDataAgentWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDataAgentWorkspaceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a document from a specified knowledge base.</p>
     * 
     * @param request DeleteDocumentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDocumentResponse
     */
    public DeleteDocumentResponse deleteDocumentWithOptions(DeleteDocumentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.documentName)) {
            body.put("DocumentName", request.documentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDocument"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDocumentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a document from a specified knowledge base.</p>
     * 
     * @param request DeleteDocumentRequest
     * @return DeleteDocumentResponse
     */
    public DeleteDocumentResponse deleteDocument(DeleteDocumentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDocumentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes chunks from a document in a knowledge base.</p>
     * 
     * @param tmpReq DeleteDocumentChunksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteDocumentChunksResponse
     */
    public DeleteDocumentChunksResponse deleteDocumentChunksWithOptions(DeleteDocumentChunksRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DeleteDocumentChunksShrinkRequest request = new DeleteDocumentChunksShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.chunkIds)) {
            request.chunkIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.chunkIds, "ChunkIds", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chunkIdsShrink)) {
            body.put("ChunkIds", request.chunkIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.documentName)) {
            body.put("DocumentName", request.documentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteDocumentChunks"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteDocumentChunksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes chunks from a document in a knowledge base.</p>
     * 
     * @param request DeleteDocumentChunksRequest
     * @return DeleteDocumentChunksResponse
     */
    public DeleteDocumentChunksResponse deleteDocumentChunks(DeleteDocumentChunksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteDocumentChunksWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>DeleteFileUpload</p>
     * 
     * @param request DeleteFileUploadRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteFileUploadResponse
     */
    public DeleteFileUploadResponse deleteFileUploadWithOptions(DeleteFileUploadRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callFrom)) {
            query.put("CallFrom", request.callFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileId)) {
            query.put("FileId", request.fileId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteFileUpload"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteFileUploadResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>DeleteFileUpload</p>
     * 
     * @param request DeleteFileUploadRequest
     * @return DeleteFileUploadResponse
     */
    public DeleteFileUploadResponse deleteFileUpload(DeleteFileUploadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteFileUploadWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an Ossie model from onemeta 3.0.</p>
     * 
     * @param request DeleteOneMetaOssieModelRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteOneMetaOssieModelResponse
     */
    public DeleteOneMetaOssieModelResponse deleteOneMetaOssieModelWithOptions(DeleteOneMetaOssieModelRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeUuid)) {
            query.put("KnowledgeUuid", request.knowledgeUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteOneMetaOssieModel"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteOneMetaOssieModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes an Ossie model from onemeta 3.0.</p>
     * 
     * @param request DeleteOneMetaOssieModelRequest
     * @return DeleteOneMetaOssieModelResponse
     */
    public DeleteOneMetaOssieModelResponse deleteOneMetaOssieModel(DeleteOneMetaOssieModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteOneMetaOssieModelWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a knowledge base in OneMeta 3.0.</p>
     * 
     * @param request DeleteOneMetaSqlTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteOneMetaSqlTemplateResponse
     */
    public DeleteOneMetaSqlTemplateResponse deleteOneMetaSqlTemplateWithOptions(DeleteOneMetaSqlTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeUuid)) {
            query.put("KnowledgeUuid", request.knowledgeUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteOneMetaSqlTemplate"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteOneMetaSqlTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a knowledge base in OneMeta 3.0.</p>
     * 
     * @param request DeleteOneMetaSqlTemplateRequest
     * @return DeleteOneMetaSqlTemplateResponse
     */
    public DeleteOneMetaSqlTemplateResponse deleteOneMetaSqlTemplate(DeleteOneMetaSqlTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteOneMetaSqlTemplateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation permanently removes a specified code file or directory.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a code file or directory from a workspace.</p>
     * 
     * @param request DeleteWorkspaceCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteWorkspaceCodeResponse
     */
    public DeleteWorkspaceCodeResponse deleteWorkspaceCodeWithOptions(DeleteWorkspaceCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            query.put("Path", request.path);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.repo)) {
            query.put("Repo", request.repo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.symlink)) {
            query.put("Symlink", request.symlink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteWorkspaceCode"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteWorkspaceCodeResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation permanently removes a specified code file or directory.</p>
     * 
     * <b>summary</b> : 
     * <p>Deletes a code file or directory from a workspace.</p>
     * 
     * @param request DeleteWorkspaceCodeRequest
     * @return DeleteWorkspaceCodeResponse
     */
    public DeleteWorkspaceCodeResponse deleteWorkspaceCode(DeleteWorkspaceCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteWorkspaceCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a custom agent by custom agent ID.</p>
     * 
     * @param request DescribeCustomAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeCustomAgentResponse
     */
    public DescribeCustomAgentResponse describeCustomAgentWithOptions(DescribeCustomAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customAgentId)) {
            query.put("CustomAgentId", request.customAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeCustomAgent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeCustomAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a custom agent by custom agent ID.</p>
     * 
     * @param request DescribeCustomAgentRequest
     * @return DescribeCustomAgentResponse
     */
    public DescribeCustomAgentResponse describeCustomAgent(DescribeCustomAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeCustomAgentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>DescribeCustomAgentMonitorMetrics - Retrieves monitoring metrics data for custom agents, including trend data.</p>
     * 
     * @param request DescribeCustomAgentMonitorMetricsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeCustomAgentMonitorMetricsResponse
     */
    public DescribeCustomAgentMonitorMetricsResponse describeCustomAgentMonitorMetricsWithOptions(DescribeCustomAgentMonitorMetricsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customAgentId)) {
            query.put("CustomAgentId", request.customAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularity)) {
            query.put("Granularity", request.granularity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryType)) {
            query.put("QueryType", request.queryType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeCustomAgentMonitorMetrics"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeCustomAgentMonitorMetricsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>DescribeCustomAgentMonitorMetrics - Retrieves monitoring metrics data for custom agents, including trend data.</p>
     * 
     * @param request DescribeCustomAgentMonitorMetricsRequest
     * @return DescribeCustomAgentMonitorMetricsResponse
     */
    public DescribeCustomAgentMonitorMetricsResponse describeCustomAgentMonitorMetrics(DescribeCustomAgentMonitorMetricsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeCustomAgentMonitorMetricsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries DataAgent metrics.</p>
     * 
     * @param request DescribeDataAgentMetricsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDataAgentMetricsResponse
     */
    public DescribeDataAgentMetricsResponse describeDataAgentMetricsWithOptions(DescribeDataAgentMetricsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metricNames)) {
            query.put("MetricNames", request.metricNames);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metricType)) {
            query.put("MetricType", request.metricType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDataAgentMetrics"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDataAgentMetricsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries DataAgent metrics.</p>
     * 
     * @param request DescribeDataAgentMetricsRequest
     * @return DescribeDataAgentMetricsResponse
     */
    public DescribeDataAgentMetricsResponse describeDataAgentMetrics(DescribeDataAgentMetricsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDataAgentMetricsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the description of a DataAgent session.</p>
     * 
     * @param request DescribeDataAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDataAgentSessionResponse
     */
    public DescribeDataAgentSessionResponse describeDataAgentSessionWithOptions(DescribeDataAgentSessionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDataAgentSession"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDataAgentSessionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the description of a DataAgent session.</p>
     * 
     * @param request DescribeDataAgentSessionRequest
     * @return DescribeDataAgentSessionResponse
     */
    public DescribeDataAgentSessionResponse describeDataAgentSession(DescribeDataAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDataAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the download link for a DataAgent skill.</p>
     * 
     * @param request DescribeDataAgentSkillDownloadRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDataAgentSkillDownloadResponse
     */
    public DescribeDataAgentSkillDownloadResponse describeDataAgentSkillDownloadWithOptions(DescribeDataAgentSkillDownloadRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.skillId)) {
            query.put("SkillId", request.skillId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDataAgentSkillDownload"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDataAgentSkillDownloadResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the download link for a DataAgent skill.</p>
     * 
     * @param request DescribeDataAgentSkillDownloadRequest
     * @return DescribeDataAgentSkillDownloadResponse
     */
    public DescribeDataAgentSkillDownloadResponse describeDataAgentSkillDownload(DescribeDataAgentSkillDownloadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDataAgentSkillDownloadWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Invokes the DescribeDataAgentTheme operation to query the details of a single DataAgent theme, including the theme name, stage, source, common scenarios, description, and creation and modification times.</p>
     * 
     * @param request DescribeDataAgentThemeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDataAgentThemeResponse
     */
    public DescribeDataAgentThemeResponse describeDataAgentThemeWithOptions(DescribeDataAgentThemeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.themeId)) {
            query.put("ThemeId", request.themeId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDataAgentTheme"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDataAgentThemeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Invokes the DescribeDataAgentTheme operation to query the details of a single DataAgent theme, including the theme name, stage, source, common scenarios, description, and creation and modification times.</p>
     * 
     * @param request DescribeDataAgentThemeRequest
     * @return DescribeDataAgentThemeResponse
     */
    public DescribeDataAgentThemeResponse describeDataAgentTheme(DescribeDataAgentThemeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDataAgentThemeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the computed data permissions of a specified user for administrators, including the default data access policy, table permissions, and row and column permissions.</p>
     * 
     * @param tmpReq DescribeDataAgentUserPermissionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDataAgentUserPermissionsResponse
     */
    public DescribeDataAgentUserPermissionsResponse describeDataAgentUserPermissionsWithOptions(DescribeDataAgentUserPermissionsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        DescribeDataAgentUserPermissionsShrinkRequest request = new DescribeDataAgentUserPermissionsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.databaseScopes)) {
            request.databaseScopesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.databaseScopes, "DatabaseScopes", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.databaseScopesShrink)) {
            query.put("DatabaseScopes", request.databaseScopesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userKey)) {
            query.put("UserKey", request.userKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDataAgentUserPermissions"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDataAgentUserPermissionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the computed data permissions of a specified user for administrators, including the default data access policy, table permissions, and row and column permissions.</p>
     * 
     * @param request DescribeDataAgentUserPermissionsRequest
     * @return DescribeDataAgentUserPermissionsResponse
     */
    public DescribeDataAgentUserPermissionsResponse describeDataAgentUserPermissions(DescribeDataAgentUserPermissionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDataAgentUserPermissionsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a specific document.</p>
     * 
     * @param request DescribeDocumentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeDocumentResponse
     */
    public DescribeDocumentResponse describeDocumentWithOptions(DescribeDocumentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.documentName)) {
            body.put("DocumentName", request.documentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeDocument"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeDocumentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a specific document.</p>
     * 
     * @param request DescribeDocumentRequest
     * @return DescribeDocumentResponse
     */
    public DescribeDocumentResponse describeDocument(DescribeDocumentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeDocumentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the signature information for file uploads.</p>
     * 
     * @param request DescribeFileUploadSignatureRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeFileUploadSignatureResponse
     */
    public DescribeFileUploadSignatureResponse describeFileUploadSignatureWithOptions(DescribeFileUploadSignatureRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callFrom)) {
            query.put("CallFrom", request.callFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeFileUploadSignature"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeFileUploadSignatureResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the signature information for file uploads.</p>
     * 
     * @param request DescribeFileUploadSignatureRequest
     * @return DescribeFileUploadSignatureResponse
     */
    public DescribeFileUploadSignatureResponse describeFileUploadSignature(DescribeFileUploadSignatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeFileUploadSignatureWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistics of a knowledge base.</p>
     * 
     * @param request DescribeKnowledgeBaseStatsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeKnowledgeBaseStatsResponse
     */
    public DescribeKnowledgeBaseStatsResponse describeKnowledgeBaseStatsWithOptions(DescribeKnowledgeBaseStatsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            query.put("KbUuid", request.kbUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeKnowledgeBaseStats"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeKnowledgeBaseStatsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the statistics of a knowledge base.</p>
     * 
     * @param request DescribeKnowledgeBaseStatsRequest
     * @return DescribeKnowledgeBaseStatsResponse
     */
    public DescribeKnowledgeBaseStatsResponse describeKnowledgeBaseStats(DescribeKnowledgeBaseStatsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeKnowledgeBaseStatsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Generates a signature to upload a document to a knowledge base.</p>
     * 
     * @param request DescribeKnowledgeBaseUploadSignatureRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeKnowledgeBaseUploadSignatureResponse
     */
    public DescribeKnowledgeBaseUploadSignatureResponse describeKnowledgeBaseUploadSignatureWithOptions(DescribeKnowledgeBaseUploadSignatureRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            query.put("KbUuid", request.kbUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeKnowledgeBaseUploadSignature"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeKnowledgeBaseUploadSignatureResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Generates a signature to upload a document to a knowledge base.</p>
     * 
     * @param request DescribeKnowledgeBaseUploadSignatureRequest
     * @return DescribeKnowledgeBaseUploadSignatureResponse
     */
    public DescribeKnowledgeBaseUploadSignatureResponse describeKnowledgeBaseUploadSignature(DescribeKnowledgeBaseUploadSignatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeKnowledgeBaseUploadSignatureWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the signature information for uploading skill files.</p>
     * 
     * @param request DescribeSkillFileUploadSignatureRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeSkillFileUploadSignatureResponse
     */
    public DescribeSkillFileUploadSignatureResponse describeSkillFileUploadSignatureWithOptions(DescribeSkillFileUploadSignatureRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeSkillFileUploadSignature"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeSkillFileUploadSignatureResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the signature information for uploading skill files.</p>
     * 
     * @param request DescribeSkillFileUploadSignatureRequest
     * @return DescribeSkillFileUploadSignatureResponse
     */
    public DescribeSkillFileUploadSignatureResponse describeSkillFileUploadSignature(DescribeSkillFileUploadSignatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeSkillFileUploadSignatureWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Processes the file upload callback.</p>
     * 
     * @param request FileUploadCallbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return FileUploadCallbackResponse
     */
    public FileUploadCallbackResponse fileUploadCallbackWithOptions(FileUploadCallbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callFrom)) {
            query.put("CallFrom", request.callFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileSize)) {
            query.put("FileSize", request.fileSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.filename)) {
            query.put("Filename", request.filename);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucket)) {
            query.put("OssBucket", request.ossBucket);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uploadLocation)) {
            query.put("UploadLocation", request.uploadLocation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "FileUploadCallback"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new FileUploadCallbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Processes the file upload callback.</p>
     * 
     * @param request FileUploadCallbackRequest
     * @return FileUploadCallbackResponse
     */
    public FileUploadCallbackResponse fileUploadCallback(FileUploadCallbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.fileUploadCallbackWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Specify the install token issued by IssueAgenticInstallToken to query the agent generated or reused after the token is redeemed. The request fails if the install token does not exist. If the token has not been redeemed, or the associated credential or agent does not exist, the API call succeeds but Data is empty.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the agent associated with an install token after redemption. Data is empty if the token has not been redeemed.</p>
     * 
     * @param request GetAgenticAgentByInstallTokenRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgenticAgentByInstallTokenResponse
     */
    public GetAgenticAgentByInstallTokenResponse getAgenticAgentByInstallTokenWithOptions(GetAgenticAgentByInstallTokenRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.installToken)) {
            query.put("InstallToken", request.installToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgenticAgentByInstallToken"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgenticAgentByInstallTokenResponse());
    }

    /**
     * <b>description</b> :
     * <p>Specify the install token issued by IssueAgenticInstallToken to query the agent generated or reused after the token is redeemed. The request fails if the install token does not exist. If the token has not been redeemed, or the associated credential or agent does not exist, the API call succeeds but Data is empty.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the agent associated with an install token after redemption. Data is empty if the token has not been redeemed.</p>
     * 
     * @param request GetAgenticAgentByInstallTokenRequest
     * @return GetAgenticAgentByInstallTokenResponse
     */
    public GetAgenticAgentByInstallTokenResponse getAgenticAgentByInstallToken(GetAgenticAgentByInstallTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgenticAgentByInstallTokenWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an Agentic DMS catalog based on the catalog UUID.</p>
     * 
     * @param request GetAgenticCatalogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgenticCatalogResponse
     */
    public GetAgenticCatalogResponse getAgenticCatalogWithOptions(GetAgenticCatalogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgenticCatalog"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgenticCatalogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an Agentic DMS catalog based on the catalog UUID.</p>
     * 
     * @param request GetAgenticCatalogRequest
     * @return GetAgenticCatalogResponse
     */
    public GetAgenticCatalogResponse getAgenticCatalog(GetAgenticCatalogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgenticCatalogWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the connection, authentication, status, and metadata catalog information of a specified data source under the current account. Only masked values are returned for passwords.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a data source by UUID.</p>
     * 
     * @param request GetAgenticDataSourceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgenticDataSourceResponse
     */
    public GetAgenticDataSourceResponse getAgenticDataSourceWithOptions(GetAgenticDataSourceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceUuid)) {
            query.put("DataSourceUuid", request.dataSourceUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgenticDataSource"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgenticDataSourceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the connection, authentication, status, and metadata catalog information of a specified data source under the current account. Only masked values are returned for passwords.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the details of a data source by UUID.</p>
     * 
     * @param request GetAgenticDataSourceRequest
     * @return GetAgenticDataSourceResponse
     */
    public GetAgenticDataSourceResponse getAgenticDataSource(GetAgenticDataSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgenticDataSourceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a database in Agentic DMS by database UUID.</p>
     * 
     * @param request GetAgenticDatabaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgenticDatabaseResponse
     */
    public GetAgenticDatabaseResponse getAgenticDatabaseWithOptions(GetAgenticDatabaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgenticDatabase"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgenticDatabaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a database in Agentic DMS by database UUID.</p>
     * 
     * @param request GetAgenticDatabaseRequest
     * @return GetAgenticDatabaseResponse
     */
    public GetAgenticDatabaseResponse getAgenticDatabase(GetAgenticDatabaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgenticDatabaseWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the fields of a table based on the database UUID and the fully qualified name of the table.</p>
     * 
     * @param request GetAgenticTableColumnRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgenticTableColumnResponse
     */
    public GetAgenticTableColumnResponse getAgenticTableColumnWithOptions(GetAgenticTableColumnRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableQualifiedName)) {
            query.put("TableQualifiedName", request.tableQualifiedName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgenticTableColumn"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgenticTableColumnResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the fields of a table based on the database UUID and the fully qualified name of the table.</p>
     * 
     * @param request GetAgenticTableColumnRequest
     * @return GetAgenticTableColumnResponse
     */
    public GetAgenticTableColumnResponse getAgenticTableColumn(GetAgenticTableColumnRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgenticTableColumnWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the indexes of a table based on the database UUID and the fully qualified name of the table.</p>
     * 
     * @param request GetAgenticTableIndexRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAgenticTableIndexResponse
     */
    public GetAgenticTableIndexResponse getAgenticTableIndexWithOptions(GetAgenticTableIndexRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableQualifiedName)) {
            query.put("TableQualifiedName", request.tableQualifiedName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAgenticTableIndex"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAgenticTableIndexResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the indexes of a table based on the database UUID and the fully qualified name of the table.</p>
     * 
     * @param request GetAgenticTableIndexRequest
     * @return GetAgenticTableIndexResponse
     */
    public GetAgenticTableIndexResponse getAgenticTableIndex(GetAgenticTableIndexRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAgenticTableIndexWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an Airflow instance.</p>
     * 
     * @param request GetAirflowRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAirflowResponse
     */
    public GetAirflowResponse getAirflowWithOptions(GetAirflowRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.airflowId)) {
            query.put("AirflowId", request.airflowId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAirflow"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAirflowResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an Airflow instance.</p>
     * 
     * @param request GetAirflowRequest
     * @return GetAirflowResponse
     */
    public GetAirflowResponse getAirflow(GetAirflowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getAirflowWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request Description</h2>
     * <ul>
     * <li>The response is returned as an SSE stream, where each event follows the <code>SSEEvent</code> schema and contains meta-information such as the message level.</li>
     * <li>The <code>content</code> field in each SSE event may carry actual message text or a JSON object, depending on the value of <code>content_type</code>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves chat content from a specific checkpoint by specifying the session ID and AgentId.</p>
     * 
     * @param request GetChatContentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetChatContentResponse
     */
    public GetChatContentResponse getChatContentWithOptions(GetChatContentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            query.put("AgentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.checkpoint)) {
            query.put("Checkpoint", request.checkpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetChatContent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetChatContentResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request Description</h2>
     * <ul>
     * <li>The response is returned as an SSE stream, where each event follows the <code>SSEEvent</code> schema and contains meta-information such as the message level.</li>
     * <li>The <code>content</code> field in each SSE event may carry actual message text or a JSON object, depending on the value of <code>content_type</code>.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Retrieves chat content from a specific checkpoint by specifying the session ID and AgentId.</p>
     * 
     * @param request GetChatContentRequest
     * @return GetChatContentResponse
     */
    public GetChatContentResponse getChatContent(GetChatContentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getChatContentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an MCP Server by its ID, including the workspace, network, connection method, and running status.</p>
     * 
     * @param request GetDataAgentMcpRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataAgentMcpResponse
     */
    public GetDataAgentMcpResponse getDataAgentMcpWithOptions(GetDataAgentMcpRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.mcpServerId)) {
            query.put("McpServerId", request.mcpServerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataAgentMcp"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataAgentMcpResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an MCP Server by its ID, including the workspace, network, connection method, and running status.</p>
     * 
     * @param request GetDataAgentMcpRequest
     * @return GetDataAgentMcpResponse
     */
    public GetDataAgentMcpResponse getDataAgentMcp(GetDataAgentMcpRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDataAgentMcpWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves information about a RAM user that belongs to an Alibaba Cloud account.</p>
     * 
     * @param request GetDataAgentSubAccountInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataAgentSubAccountInfoResponse
     */
    public GetDataAgentSubAccountInfoResponse getDataAgentSubAccountInfoWithOptions(GetDataAgentSubAccountInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subAccountId)) {
            query.put("SubAccountId", request.subAccountId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataAgentSubAccountInfo"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataAgentSubAccountInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves information about a RAM user that belongs to an Alibaba Cloud account.</p>
     * 
     * @param request GetDataAgentSubAccountInfoRequest
     * @return GetDataAgentSubAccountInfoResponse
     */
    public GetDataAgentSubAccountInfoResponse getDataAgentSubAccountInfo(GetDataAgentSubAccountInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDataAgentSubAccountInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the model usage summary data of DataAgent analysis tasks within a specified time range, including the number of models used, total number of model calls, total tokens consumed, and peak TPM. This data is used to analyze and monitor the model resource consumption of DataAgent analysis tasks.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the model usage summary of DataAgent analysis tasks within a specified time range, including the number of models used, total number of calls, total tokens consumed, and peak TPM.</p>
     * 
     * @param tmpReq GetDataAgentTaskModelUsageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataAgentTaskModelUsageResponse
     */
    public GetDataAgentTaskModelUsageResponse getDataAgentTaskModelUsageWithOptions(GetDataAgentTaskModelUsageRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetDataAgentTaskModelUsageShrinkRequest request = new GetDataAgentTaskModelUsageShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.instanceIds)) {
            request.instanceIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.instanceIds, "InstanceIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIdsShrink)) {
            query.put("InstanceIds", request.instanceIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payLevel)) {
            query.put("PayLevel", request.payLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataAgentTaskModelUsage"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataAgentTaskModelUsageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the model usage summary data of DataAgent analysis tasks within a specified time range, including the number of models used, total number of model calls, total tokens consumed, and peak TPM. This data is used to analyze and monitor the model resource consumption of DataAgent analysis tasks.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the model usage summary of DataAgent analysis tasks within a specified time range, including the number of models used, total number of calls, total tokens consumed, and peak TPM.</p>
     * 
     * @param request GetDataAgentTaskModelUsageRequest
     * @return GetDataAgentTaskModelUsageResponse
     */
    public GetDataAgentTaskModelUsageResponse getDataAgentTaskModelUsage(GetDataAgentTaskModelUsageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDataAgentTaskModelUsageWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the time-series metrics of tokens per minute (TPM) for DataAgent analytical task model usage within a specified time range, and returns the number of tokens consumed in each statistical interval at a minute-level granularity to analyze the trend of model usage over time.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the time-series metrics of tokens per minute (TPM) for DataAgent analytical task model usage within a specified time range, and returns the token consumption at each time point at a minute-level granularity.</p>
     * 
     * @param tmpReq GetDataAgentTaskModelUsageMetricsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataAgentTaskModelUsageMetricsResponse
     */
    public GetDataAgentTaskModelUsageMetricsResponse getDataAgentTaskModelUsageMetricsWithOptions(GetDataAgentTaskModelUsageMetricsRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetDataAgentTaskModelUsageMetricsShrinkRequest request = new GetDataAgentTaskModelUsageMetricsShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.instanceIds)) {
            request.instanceIdsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.instanceIds, "InstanceIds", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.beginTime)) {
            query.put("BeginTime", request.beginTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceIdsShrink)) {
            query.put("InstanceIds", request.instanceIdsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payLevel)) {
            query.put("PayLevel", request.payLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataAgentTaskModelUsageMetrics"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataAgentTaskModelUsageMetricsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the time-series metrics of tokens per minute (TPM) for DataAgent analytical task model usage within a specified time range, and returns the number of tokens consumed in each statistical interval at a minute-level granularity to analyze the trend of model usage over time.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the time-series metrics of tokens per minute (TPM) for DataAgent analytical task model usage within a specified time range, and returns the token consumption at each time point at a minute-level granularity.</p>
     * 
     * @param request GetDataAgentTaskModelUsageMetricsRequest
     * @return GetDataAgentTaskModelUsageMetricsResponse
     */
    public GetDataAgentTaskModelUsageMetricsResponse getDataAgentTaskModelUsageMetrics(GetDataAgentTaskModelUsageMetricsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDataAgentTaskModelUsageMetricsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Calls the GetDataAgentThemeUploadSignature operation to obtain OSS direct upload credentials for uploading a DataAgent theme file. After obtaining the credentials, use the PostObject method to upload the theme file directly to OSS. After the upload is complete, call the CreateDataAgentTheme operation with the returned ThemeId to complete theme creation.
     * For more information, see <a href="https://www.alibabacloud.com/help/en/oss/user-guide/client-direct-transmission/">https://www.alibabacloud.com/help/en/oss/user-guide/client-direct-transmission/</a>.</p>
     * 
     * @param request GetDataAgentThemeUploadSignatureRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataAgentThemeUploadSignatureResponse
     */
    public GetDataAgentThemeUploadSignatureResponse getDataAgentThemeUploadSignatureWithOptions(GetDataAgentThemeUploadSignatureRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.themeId)) {
            query.put("ThemeId", request.themeId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataAgentThemeUploadSignature"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataAgentThemeUploadSignatureResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Calls the GetDataAgentThemeUploadSignature operation to obtain OSS direct upload credentials for uploading a DataAgent theme file. After obtaining the credentials, use the PostObject method to upload the theme file directly to OSS. After the upload is complete, call the CreateDataAgentTheme operation with the returned ThemeId to complete theme creation.
     * For more information, see <a href="https://www.alibabacloud.com/help/en/oss/user-guide/client-direct-transmission/">https://www.alibabacloud.com/help/en/oss/user-guide/client-direct-transmission/</a>.</p>
     * 
     * @param request GetDataAgentThemeUploadSignatureRequest
     * @return GetDataAgentThemeUploadSignatureResponse
     */
    public GetDataAgentThemeUploadSignatureResponse getDataAgentThemeUploadSignature(GetDataAgentThemeUploadSignatureRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDataAgentThemeUploadSignatureWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a collaborative workspace.</p>
     * 
     * @param request GetDataAgentWorkspaceInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDataAgentWorkspaceInfoResponse
     */
    public GetDataAgentWorkspaceInfoResponse getDataAgentWorkspaceInfoWithOptions(GetDataAgentWorkspaceInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDataAgentWorkspaceInfo"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDataAgentWorkspaceInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a collaborative workspace.</p>
     * 
     * @param request GetDataAgentWorkspaceInfoRequest
     * @return GetDataAgentWorkspaceInfoResponse
     */
    public GetDataAgentWorkspaceInfoResponse getDataAgentWorkspaceInfo(GetDataAgentWorkspaceInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getDataAgentWorkspaceInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the connectivity and tool list results of an MCP server based on the session ID returned when the detection was started.</p>
     * 
     * @param request GetListMcpServerToolsResultRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetListMcpServerToolsResultResponse
     */
    public GetListMcpServerToolsResultResponse getListMcpServerToolsResultWithOptions(GetListMcpServerToolsResultRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpServerUuid)) {
            query.put("McpServerUuid", request.mcpServerUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetListMcpServerToolsResult"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetListMcpServerToolsResultResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the connectivity and tool list results of an MCP server based on the session ID returned when the detection was started.</p>
     * 
     * @param request GetListMcpServerToolsResultRequest
     * @return GetListMcpServerToolsResultResponse
     */
    public GetListMcpServerToolsResultResponse getListMcpServerToolsResult(GetListMcpServerToolsResultRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getListMcpServerToolsResultWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the OAuth authorization URL required for the current user to bind a Lark account. After the user completes the authorization, the system automatically binds their Lark account.</p>
     * 
     * @param request GetMyAgenticNotificationChannelAuthorizeUrlRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetMyAgenticNotificationChannelAuthorizeUrlResponse
     */
    public GetMyAgenticNotificationChannelAuthorizeUrlResponse getMyAgenticNotificationChannelAuthorizeUrlWithOptions(GetMyAgenticNotificationChannelAuthorizeUrlRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("Channel", request.channel);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetMyAgenticNotificationChannelAuthorizeUrl"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetMyAgenticNotificationChannelAuthorizeUrlResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the OAuth authorization URL required for the current user to bind a Lark account. After the user completes the authorization, the system automatically binds their Lark account.</p>
     * 
     * @param request GetMyAgenticNotificationChannelAuthorizeUrlRequest
     * @return GetMyAgenticNotificationChannelAuthorizeUrlResponse
     */
    public GetMyAgenticNotificationChannelAuthorizeUrlResponse getMyAgenticNotificationChannelAuthorizeUrl(GetMyAgenticNotificationChannelAuthorizeUrlRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getMyAgenticNotificationChannelAuthorizeUrlWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a task to schedule and run a Notebook file.</p>
     * 
     * @param request GetNotebookAndSubmitTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNotebookAndSubmitTaskResponse
     */
    public GetNotebookAndSubmitTaskResponse getNotebookAndSubmitTaskWithOptions(GetNotebookAndSubmitTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.params)) {
            body.put("Params", request.params);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            body.put("Path", request.path);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.retry)) {
            body.put("Retry", request.retry);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            body.put("SessionId", request.sessionId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNotebookAndSubmitTask"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNotebookAndSubmitTaskResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a task to schedule and run a Notebook file.</p>
     * 
     * @param request GetNotebookAndSubmitTaskRequest
     * @return GetNotebookAndSubmitTaskResponse
     */
    public GetNotebookAndSubmitTaskResponse getNotebookAndSubmitTask(GetNotebookAndSubmitTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getNotebookAndSubmitTaskWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the execution status of a Notebook task.</p>
     * 
     * @param request GetNotebookTaskStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetNotebookTaskStatusResponse
     */
    public GetNotebookTaskStatusResponse getNotebookTaskStatusWithOptions(GetNotebookTaskStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetNotebookTaskStatus"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetNotebookTaskStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the execution status of a Notebook task.</p>
     * 
     * @param request GetNotebookTaskStatusRequest
     * @return GetNotebookTaskStatusResponse
     */
    public GetNotebookTaskStatusResponse getNotebookTaskStatus(GetNotebookTaskStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getNotebookTaskStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the Ossie model of onemeta 3.0.</p>
     * 
     * @param request GetOneMetaOssieModelRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetOneMetaOssieModelResponse
     */
    public GetOneMetaOssieModelResponse getOneMetaOssieModelWithOptions(GetOneMetaOssieModelRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.docFormat)) {
            body.put("DocFormat", request.docFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeUuid)) {
            body.put("KnowledgeUuid", request.knowledgeUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetOneMetaOssieModel"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetOneMetaOssieModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the Ossie model of onemeta 3.0.</p>
     * 
     * @param request GetOneMetaOssieModelRequest
     * @return GetOneMetaOssieModelResponse
     */
    public GetOneMetaOssieModelResponse getOneMetaOssieModel(GetOneMetaOssieModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getOneMetaOssieModelWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, the service endpoint must match the region where the instance resides. Otherwise, the complete SQL window operation logs cannot be retrieved.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the operation logs of the SQL window.</p>
     * 
     * @param request GetSqlConsoleOperationLogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSqlConsoleOperationLogResponse
     */
    public GetSqlConsoleOperationLogResponse getSqlConsoleOperationLogWithOptions(GetSqlConsoleOperationLogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceId)) {
            query.put("InstanceId", request.instanceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            query.put("Schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sqlType)) {
            query.put("SqlType", request.sqlType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            query.put("Username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSqlConsoleOperationLog"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSqlConsoleOperationLogResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, the service endpoint must match the region where the instance resides. Otherwise, the complete SQL window operation logs cannot be retrieved.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the operation logs of the SQL window.</p>
     * 
     * @param request GetSqlConsoleOperationLogRequest
     * @return GetSqlConsoleOperationLogResponse
     */
    public GetSqlConsoleOperationLogResponse getSqlConsoleOperationLog(GetSqlConsoleOperationLogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSqlConsoleOperationLogWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Obtains the resource configuration limit information and the instance purchase status of the workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Reads the content of a code file in the workspace and returns the file content along with mtime (in the header).</p>
     * 
     * @param request GetWorkspaceCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetWorkspaceCodeResponse
     */
    public GetWorkspaceCodeResponse getWorkspaceCodeWithOptions(GetWorkspaceCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.iac)) {
            query.put("Iac", request.iac);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            query.put("Path", request.path);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetWorkspaceCode"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetWorkspaceCodeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Obtains the resource configuration limit information and the instance purchase status of the workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Reads the content of a code file in the workspace and returns the file content along with mtime (in the header).</p>
     * 
     * @param request GetWorkspaceCodeRequest
     * @return GetWorkspaceCodeResponse
     */
    public GetWorkspaceCodeResponse getWorkspaceCode(GetWorkspaceCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getWorkspaceCodeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation retrieves the deployment configuration of a workspace. The configuration includes details such as repository and branch information, and directories to exclude.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the deployment configuration of a workspace.</p>
     * 
     * @param request GetWorkspaceCodePublishSettingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetWorkspaceCodePublishSettingResponse
     */
    public GetWorkspaceCodePublishSettingResponse getWorkspaceCodePublishSettingWithOptions(GetWorkspaceCodePublishSettingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetWorkspaceCodePublishSetting"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetWorkspaceCodePublishSettingResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation retrieves the deployment configuration of a workspace. The configuration includes details such as repository and branch information, and directories to exclude.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the deployment configuration of a workspace.</p>
     * 
     * @param request GetWorkspaceCodePublishSettingRequest
     * @return GetWorkspaceCodePublishSettingResponse
     */
    public GetWorkspaceCodePublishSettingResponse getWorkspaceCodePublishSetting(GetWorkspaceCodePublishSettingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getWorkspaceCodePublishSettingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the resource quotas and instance status for a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Returns the quota for a workspace.</p>
     * 
     * @param request GetWorkspaceQuotaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetWorkspaceQuotaResponse
     */
    public GetWorkspaceQuotaResponse getWorkspaceQuotaWithOptions(GetWorkspaceQuotaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetWorkspaceQuota"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetWorkspaceQuotaResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the resource quotas and instance status for a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Returns the quota for a workspace.</p>
     * 
     * @param request GetWorkspaceQuotaRequest
     * @return GetWorkspaceQuotaResponse
     */
    public GetWorkspaceQuotaResponse getWorkspaceQuota(GetWorkspaceQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getWorkspaceQuotaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an SQL template.</p>
     * 
     * @param request ImportOneMetaOssieModelRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ImportOneMetaOssieModelResponse
     */
    public ImportOneMetaOssieModelResponse importOneMetaOssieModelWithOptions(ImportOneMetaOssieModelRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.docFormat)) {
            query.put("DocFormat", request.docFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.document)) {
            query.put("Document", request.document);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("Source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ImportOneMetaOssieModel"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ImportOneMetaOssieModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates an SQL template.</p>
     * 
     * @param request ImportOneMetaOssieModelRequest
     * @return ImportOneMetaOssieModelResponse
     */
    public ImportOneMetaOssieModelResponse importOneMetaOssieModel(ImportOneMetaOssieModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.importOneMetaOssieModelWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Installs all currently available system MCP services for a specified Data Agent workspace.</p>
     * 
     * @param request InitWorkspaceSystemMcpServerRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return InitWorkspaceSystemMcpServerResponse
     */
    public InitWorkspaceSystemMcpServerResponse initWorkspaceSystemMcpServerWithOptions(InitWorkspaceSystemMcpServerRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InitWorkspaceSystemMcpServer"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InitWorkspaceSystemMcpServerResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Installs all currently available system MCP services for a specified Data Agent workspace.</p>
     * 
     * @param request InitWorkspaceSystemMcpServerRequest
     * @return InitWorkspaceSystemMcpServerResponse
     */
    public InitWorkspaceSystemMcpServerResponse initWorkspaceSystemMcpServer(InitWorkspaceSystemMcpServerRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.initWorkspaceSystemMcpServerWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Imports an MCP into DataAgent.</p>
     * 
     * <b>summary</b> : 
     * <p>Imports an MCP into DataAgent.</p>
     * 
     * @param request InstallDataAgentMcpRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return InstallDataAgentMcpResponse
     */
    public InstallDataAgentMcpResponse installDataAgentMcpWithOptions(InstallDataAgentMcpRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endpoint)) {
            query.put("Endpoint", request.endpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromJson)) {
            query.put("FromJson", request.fromJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.headers)) {
            query.put("Headers", request.headers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.needUidInHeader)) {
            query.put("NeedUidInHeader", request.needUidInHeader);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.netType)) {
            query.put("NetType", request.netType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transportType)) {
            query.put("TransportType", request.transportType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("VpcId", request.vpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vswId)) {
            query.put("VswId", request.vswId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "InstallDataAgentMcp"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new InstallDataAgentMcpResponse());
    }

    /**
     * <b>description</b> :
     * <p>Imports an MCP into DataAgent.</p>
     * 
     * <b>summary</b> : 
     * <p>Imports an MCP into DataAgent.</p>
     * 
     * @param request InstallDataAgentMcpRequest
     * @return InstallDataAgentMcpResponse
     */
    public InstallDataAgentMcpResponse installDataAgentMcp(InstallDataAgentMcpRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.installDataAgentMcpWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the catalogs in Agentic DMS. You can filter the results by catalog type and name prefix.</p>
     * 
     * @param request ListAgenticCatalogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgenticCatalogResponse
     */
    public ListAgenticCatalogResponse listAgenticCatalogWithOptions(ListAgenticCatalogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogType)) {
            query.put("CatalogType", request.catalogType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgenticCatalog"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgenticCatalogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on the catalogs in Agentic DMS. You can filter the results by catalog type and name prefix.</p>
     * 
     * @param request ListAgenticCatalogRequest
     * @return ListAgenticCatalogResponse
     */
    public ListAgenticCatalogResponse listAgenticCatalog(ListAgenticCatalogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgenticCatalogWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>You can filter data sources by type, status, endpoint, port, source, and connection target name. You can also perform a fuzzy search by name or endpoint. If multiple filter conditions are specified, the intersection of the conditions is used.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query on the data sources of the current account by using paging.</p>
     * 
     * @param request ListAgenticDataSourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgenticDataSourcesResponse
     */
    public ListAgenticDataSourcesResponse listAgenticDataSourcesWithOptions(ListAgenticDataSourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dbType)) {
            query.put("DbType", request.dbType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.host)) {
            query.put("Host", request.host);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceSource)) {
            query.put("InstanceSource", request.instanceSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.port)) {
            query.put("Port", request.port);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            query.put("Schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.state)) {
            query.put("State", request.state);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgenticDataSources"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgenticDataSourcesResponse());
    }

    /**
     * <b>description</b> :
     * <p>You can filter data sources by type, status, endpoint, port, source, and connection target name. You can also perform a fuzzy search by name or endpoint. If multiple filter conditions are specified, the intersection of the conditions is used.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query on the data sources of the current account by using paging.</p>
     * 
     * @param request ListAgenticDataSourcesRequest
     * @return ListAgenticDataSourcesResponse
     */
    public ListAgenticDataSourcesResponse listAgenticDataSources(ListAgenticDataSourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgenticDataSourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to list databases in a specified catalog. You can filter the results by name prefix and specify the sorting method.</p>
     * 
     * @param request ListAgenticDatabaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgenticDatabaseResponse
     */
    public ListAgenticDatabaseResponse listAgenticDatabaseWithOptions(ListAgenticDatabaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortFieldName)) {
            query.put("SortFieldName", request.sortFieldName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            query.put("SortOrder", request.sortOrder);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgenticDatabase"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgenticDatabaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to list databases in a specified catalog. You can filter the results by name prefix and specify the sorting method.</p>
     * 
     * @param request ListAgenticDatabaseRequest
     * @return ListAgenticDatabaseResponse
     */
    public ListAgenticDatabaseResponse listAgenticDatabase(ListAgenticDatabaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgenticDatabaseWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the SQL execution history within the current tenant and returns the results in descending order of execution start time. Only AGENT_QUERY and WORKFLOW_QUERY are included.</p>
     * 
     * @param request ListAgenticGlobalSqlExecutionHistoriesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgenticGlobalSqlExecutionHistoriesResponse
     */
    public ListAgenticGlobalSqlExecutionHistoriesResponse listAgenticGlobalSqlExecutionHistoriesWithOptions(ListAgenticGlobalSqlExecutionHistoriesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.actorId)) {
            query.put("ActorId", request.actorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.actorName)) {
            query.put("ActorName", request.actorName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.actorType)) {
            query.put("ActorType", request.actorType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.page)) {
            query.put("Page", request.page);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protectedObjectInvolved)) {
            query.put("ProtectedObjectInvolved", request.protectedObjectInvolved);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scenario)) {
            query.put("Scenario", request.scenario);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.size)) {
            query.put("Size", request.size);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sqlKeyword)) {
            query.put("SqlKeyword", request.sqlKeyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sqlType)) {
            query.put("SqlType", request.sqlType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgenticGlobalSqlExecutionHistories"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgenticGlobalSqlExecutionHistoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the SQL execution history within the current tenant and returns the results in descending order of execution start time. Only AGENT_QUERY and WORKFLOW_QUERY are included.</p>
     * 
     * @param request ListAgenticGlobalSqlExecutionHistoriesRequest
     * @return ListAgenticGlobalSqlExecutionHistoriesResponse
     */
    public ListAgenticGlobalSqlExecutionHistoriesResponse listAgenticGlobalSqlExecutionHistories(ListAgenticGlobalSqlExecutionHistoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgenticGlobalSqlExecutionHistoriesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation returns the enabled system default policies and the user policies of the current Alibaba Cloud account.</p>
     * <ul>
     * <li>System default policies are placed at the beginning of the list. Only policies in the ON (enabled) state are returned, and they are not filtered by PolicyStatus or IncludeArchived.</li>
     * <li>Page and Size are used to paginate user policies. Each call also returns up to Size enabled system default policies. Therefore, the number of entries in Data may be greater than Size, and the same system default policies may be repeatedly returned during pagination.</li>
     * <li>TotalCount is the sum of the number of all enabled system default policies and the number of user policies that meet the filter conditions.</li>
     * <li>You can use Readonly to distinguish between the two types of policies: true indicates a system default policy, and false indicates a user policy.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the user security policy of the current Alibaba Cloud account by using paging and returns the enabled system default security policy.</p>
     * 
     * @param request ListAgenticSecurityPoliciesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgenticSecurityPoliciesResponse
     */
    public ListAgenticSecurityPoliciesResponse listAgenticSecurityPoliciesWithOptions(ListAgenticSecurityPoliciesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.includeArchived)) {
            query.put("IncludeArchived", request.includeArchived);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.page)) {
            query.put("Page", request.page);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyStatus)) {
            query.put("PolicyStatus", request.policyStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.size)) {
            query.put("Size", request.size);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgenticSecurityPolicies"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgenticSecurityPoliciesResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation returns the enabled system default policies and the user policies of the current Alibaba Cloud account.</p>
     * <ul>
     * <li>System default policies are placed at the beginning of the list. Only policies in the ON (enabled) state are returned, and they are not filtered by PolicyStatus or IncludeArchived.</li>
     * <li>Page and Size are used to paginate user policies. Each call also returns up to Size enabled system default policies. Therefore, the number of entries in Data may be greater than Size, and the same system default policies may be repeatedly returned during pagination.</li>
     * <li>TotalCount is the sum of the number of all enabled system default policies and the number of user policies that meet the filter conditions.</li>
     * <li>You can use Readonly to distinguish between the two types of policies: true indicates a system default policy, and false indicates a user policy.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the user security policy of the current Alibaba Cloud account by using paging and returns the enabled system default security policy.</p>
     * 
     * @param request ListAgenticSecurityPoliciesRequest
     * @return ListAgenticSecurityPoliciesResponse
     */
    public ListAgenticSecurityPoliciesResponse listAgenticSecurityPolicies(ListAgenticSecurityPoliciesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgenticSecurityPoliciesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the SQL execution history visible to the current caller, sorted in descending order by execution start time. Only includes AGENT_QUERY and WORKFLOW_QUERY.</p>
     * 
     * @param request ListAgenticSqlExecutionHistoriesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgenticSqlExecutionHistoriesResponse
     */
    public ListAgenticSqlExecutionHistoriesResponse listAgenticSqlExecutionHistoriesWithOptions(ListAgenticSqlExecutionHistoriesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.actorId)) {
            query.put("ActorId", request.actorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.actorName)) {
            query.put("ActorName", request.actorName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.actorType)) {
            query.put("ActorType", request.actorType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.page)) {
            query.put("Page", request.page);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.protectedObjectInvolved)) {
            query.put("ProtectedObjectInvolved", request.protectedObjectInvolved);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scenario)) {
            query.put("Scenario", request.scenario);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.size)) {
            query.put("Size", request.size);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sqlKeyword)) {
            query.put("SqlKeyword", request.sqlKeyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sqlType)) {
            query.put("SqlType", request.sqlType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgenticSqlExecutionHistories"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgenticSqlExecutionHistoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the SQL execution history visible to the current caller, sorted in descending order by execution start time. Only includes AGENT_QUERY and WORKFLOW_QUERY.</p>
     * 
     * @param request ListAgenticSqlExecutionHistoriesRequest
     * @return ListAgenticSqlExecutionHistoriesResponse
     */
    public ListAgenticSqlExecutionHistoriesResponse listAgenticSqlExecutionHistories(ListAgenticSqlExecutionHistoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgenticSqlExecutionHistoriesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic information and engine metadata of tables in a specified database by using paging. You can filter the results by keyword and table type, and specify the sorting method.</p>
     * 
     * @param request ListAgenticTableBaseInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAgenticTableBaseInfoResponse
     */
    public ListAgenticTableBaseInfoResponse listAgenticTableBaseInfoWithOptions(ListAgenticTableBaseInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortFieldName)) {
            query.put("SortFieldName", request.sortFieldName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            query.put("SortOrder", request.sortOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableType)) {
            query.put("TableType", request.tableType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAgenticTableBaseInfo"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAgenticTableBaseInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic information and engine metadata of tables in a specified database by using paging. You can filter the results by keyword and table type, and specify the sorting method.</p>
     * 
     * @param request ListAgenticTableBaseInfoRequest
     * @return ListAgenticTableBaseInfoResponse
     */
    public ListAgenticTableBaseInfoResponse listAgenticTableBaseInfo(ListAgenticTableBaseInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAgenticTableBaseInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists the available Airflow versions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the available Airflow versions.</p>
     * 
     * @param request ListAirflowVersionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAirflowVersionsResponse
     */
    public ListAirflowVersionsResponse listAirflowVersionsWithOptions(ListAirflowVersionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAirflowVersions"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAirflowVersionsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists the available Airflow versions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the available Airflow versions.</p>
     * 
     * @param request ListAirflowVersionsRequest
     * @return ListAirflowVersionsResponse
     */
    public ListAirflowVersionsResponse listAirflowVersions(ListAirflowVersionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAirflowVersionsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of Airflow instances in a workspace.</p>
     * 
     * @param request ListAirflowsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAirflowsResponse
     */
    public ListAirflowsResponse listAirflowsWithOptions(ListAirflowsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageIndex)) {
            query.put("PageIndex", request.pageIndex);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skip)) {
            query.put("Skip", request.skip);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAirflows"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAirflowsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of Airflow instances in a workspace.</p>
     * 
     * @param request ListAirflowsRequest
     * @return ListAirflowsResponse
     */
    public ListAirflowsResponse listAirflows(ListAirflowsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAirflowsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>ListCustomAgent retrieves all custom agents in personal and workspace spaces</p>
     * 
     * @param request ListCustomAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCustomAgentResponse
     */
    public ListCustomAgentResponse listCustomAgentWithOptions(ListCustomAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentType)) {
            query.put("AgentType", request.agentType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryAllReleased)) {
            query.put("QueryAllReleased", request.queryAllReleased);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCustomAgent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCustomAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>ListCustomAgent retrieves all custom agents in personal and workspace spaces</p>
     * 
     * @param request ListCustomAgentRequest
     * @return ListCustomAgentResponse
     */
    public ListCustomAgentResponse listCustomAgent(ListCustomAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listCustomAgentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>ListCustomAgentMonitorSessions - Retrieves the list of monitoring sessions for custom agents.</p>
     * 
     * @param request ListCustomAgentMonitorSessionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCustomAgentMonitorSessionsResponse
     */
    public ListCustomAgentMonitorSessionsResponse listCustomAgentMonitorSessionsWithOptions(ListCustomAgentMonitorSessionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customAgentId)) {
            query.put("CustomAgentId", request.customAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryType)) {
            query.put("QueryType", request.queryType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCustomAgentMonitorSessions"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCustomAgentMonitorSessionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>ListCustomAgentMonitorSessions - Retrieves the list of monitoring sessions for custom agents.</p>
     * 
     * @param request ListCustomAgentMonitorSessionsRequest
     * @return ListCustomAgentMonitorSessionsResponse
     */
    public ListCustomAgentMonitorSessionsResponse listCustomAgentMonitorSessions(ListCustomAgentMonitorSessionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listCustomAgentMonitorSessionsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Lists the accuracy test configuration items that meet the specified conditions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the accuracy test configuration items that meet the specified conditions.</p>
     * 
     * @param request ListDataAgentAccuracyTestInstancesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentAccuracyTestInstancesResponse
     */
    public ListDataAgentAccuracyTestInstancesResponse listDataAgentAccuracyTestInstancesWithOptions(ListDataAgentAccuracyTestInstancesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestInsId)) {
            query.put("AccuracyTestInsId", request.accuracyTestInsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentAccuracyTestInstances"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentAccuracyTestInstancesResponse());
    }

    /**
     * <b>description</b> :
     * <p>Lists the accuracy test configuration items that meet the specified conditions.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists the accuracy test configuration items that meet the specified conditions.</p>
     * 
     * @param request ListDataAgentAccuracyTestInstancesRequest
     * @return ListDataAgentAccuracyTestInstancesResponse
     */
    public ListDataAgentAccuracyTestInstancesResponse listDataAgentAccuracyTestInstances(ListDataAgentAccuracyTestInstancesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentAccuracyTestInstancesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the execution results of a self-test task.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the execution results of a self-test task.</p>
     * 
     * @param request ListDataAgentAccuracyTestResultsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentAccuracyTestResultsResponse
     */
    public ListDataAgentAccuracyTestResultsResponse listDataAgentAccuracyTestResultsWithOptions(ListDataAgentAccuracyTestResultsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestInsId)) {
            query.put("AccuracyTestInsId", request.accuracyTestInsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestResultId)) {
            query.put("AccuracyTestResultId", request.accuracyTestResultId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestSubtaskId)) {
            query.put("AccuracyTestSubtaskId", request.accuracyTestSubtaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestTaskId)) {
            query.put("AccuracyTestTaskId", request.accuracyTestTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentAccuracyTestResults"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentAccuracyTestResultsResponse());
    }

    /**
     * <b>description</b> :
     * <p>Retrieves the execution results of a self-test task.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the execution results of a self-test task.</p>
     * 
     * @param request ListDataAgentAccuracyTestResultsRequest
     * @return ListDataAgentAccuracyTestResultsResponse
     */
    public ListDataAgentAccuracyTestResultsResponse listDataAgentAccuracyTestResults(ListDataAgentAccuracyTestResultsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentAccuracyTestResultsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Queries the running status of self-test nodes by using paging. If AccuracyTestInsId or AccuracyTestTaskId is empty, all test nodes are queried.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the running status of accuracy test nodes by using paging.</p>
     * 
     * @param request ListDataAgentAccuracyTestTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentAccuracyTestTasksResponse
     */
    public ListDataAgentAccuracyTestTasksResponse listDataAgentAccuracyTestTasksWithOptions(ListDataAgentAccuracyTestTasksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestInsId)) {
            query.put("AccuracyTestInsId", request.accuracyTestInsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestTaskId)) {
            query.put("AccuracyTestTaskId", request.accuracyTestTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentAccuracyTestTasks"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentAccuracyTestTasksResponse());
    }

    /**
     * <b>description</b> :
     * <p>Queries the running status of self-test nodes by using paging. If AccuracyTestInsId or AccuracyTestTaskId is empty, all test nodes are queried.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the running status of accuracy test nodes by using paging.</p>
     * 
     * @param request ListDataAgentAccuracyTestTasksRequest
     * @return ListDataAgentAccuracyTestTasksResponse
     */
    public ListDataAgentAccuracyTestTasksResponse listDataAgentAccuracyTestTasks(ListDataAgentAccuracyTestTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentAccuracyTestTasksWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries MCP Servers in a specified workspace by paging. You can filter results by name, ready status, and service type.</p>
     * 
     * @param request ListDataAgentMcpRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentMcpResponse
     */
    public ListDataAgentMcpResponse listDataAgentMcpWithOptions(ListDataAgentMcpRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readyOnly)) {
            query.put("ReadyOnly", request.readyOnly);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentMcp"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentMcpResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries MCP Servers in a specified workspace by paging. You can filter results by name, ready status, and service type.</p>
     * 
     * @param request ListDataAgentMcpRequest
     * @return ListDataAgentMcpResponse
     */
    public ListDataAgentMcpResponse listDataAgentMcp(ListDataAgentMcpRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentMcpWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the DataAgent memory list (up to 50 memories per RAM user).</p>
     * 
     * @param request ListDataAgentMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentMemoryResponse
     */
    public ListDataAgentMemoryResponse listDataAgentMemoryWithOptions(ListDataAgentMemoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contentPattern)) {
            query.put("ContentPattern", request.contentPattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromId)) {
            query.put("FromId", request.fromId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memFrom)) {
            query.put("MemFrom", request.memFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryAll)) {
            query.put("QueryAll", request.queryAll);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentMemory"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the DataAgent memory list (up to 50 memories per RAM user).</p>
     * 
     * @param request ListDataAgentMemoryRequest
     * @return ListDataAgentMemoryResponse
     */
    public ListDataAgentMemoryResponse listDataAgentMemory(ListDataAgentMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of historical Data Agent session descriptions.</p>
     * 
     * @param tmpReq ListDataAgentSessionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentSessionResponse
     */
    public ListDataAgentSessionResponse listDataAgentSessionWithOptions(ListDataAgentSessionRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ListDataAgentSessionShrinkRequest request = new ListDataAgentSessionShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.excludeSessionEntries)) {
            request.excludeSessionEntriesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.excludeSessionEntries, "ExcludeSessionEntries", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.createEndTime)) {
            query.put("CreateEndTime", request.createEndTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createStartTime)) {
            query.put("CreateStartTime", request.createStartTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.creatorId)) {
            query.put("CreatorId", request.creatorId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customAgentId)) {
            query.put("CustomAgentId", request.customAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.excludeSessionEntriesShrink)) {
            query.put("ExcludeSessionEntries", request.excludeSessionEntriesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isSaved)) {
            query.put("IsSaved", request.isSaved);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mode)) {
            query.put("Mode", request.mode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryType)) {
            query.put("QueryType", request.queryType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentSession"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentSessionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of historical Data Agent session descriptions.</p>
     * 
     * @param request ListDataAgentSessionRequest
     * @return ListDataAgentSessionResponse
     */
    public ListDataAgentSessionResponse listDataAgentSession(ListDataAgentSessionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentSessionWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of DataAgent skills.</p>
     * 
     * @param request ListDataAgentSkillMetaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentSkillMetaResponse
     */
    public ListDataAgentSkillMetaResponse listDataAgentSkillMetaWithOptions(ListDataAgentSkillMetaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillFrom)) {
            query.put("SkillFrom", request.skillFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillId)) {
            query.put("SkillId", request.skillId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.skillName)) {
            query.put("SkillName", request.skillName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentSkillMeta"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentSkillMetaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of DataAgent skills.</p>
     * 
     * @param request ListDataAgentSkillMetaRequest
     * @return ListDataAgentSkillMetaResponse
     */
    public ListDataAgentSkillMetaResponse listDataAgentSkillMeta(ListDataAgentSkillMetaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentSkillMetaWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Invokes the ListDataAgentTheme operation to perform a paging query for DataAgent themes. You can filter the themes by theme stage, source, and common scenarios.</p>
     * 
     * @param request ListDataAgentThemeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentThemeResponse
     */
    public ListDataAgentThemeResponse listDataAgentThemeWithOptions(ListDataAgentThemeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("Category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.themeFrom)) {
            query.put("ThemeFrom", request.themeFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.themeType)) {
            query.put("ThemeType", request.themeType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentTheme"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentThemeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Invokes the ListDataAgentTheme operation to perform a paging query for DataAgent themes. You can filter the themes by theme stage, source, and common scenarios.</p>
     * 
     * @param request ListDataAgentThemeRequest
     * @return ListDataAgentThemeResponse
     */
    public ListDataAgentThemeResponse listDataAgentTheme(ListDataAgentThemeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentThemeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a paginated list of collaborative workspaces under the Alibaba Cloud account.</p>
     * 
     * @param request ListDataAgentWorkspaceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentWorkspaceResponse
     */
    public ListDataAgentWorkspaceResponse listDataAgentWorkspaceWithOptions(ListDataAgentWorkspaceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.creator)) {
            query.put("Creator", request.creator);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceName)) {
            query.put("WorkspaceName", request.workspaceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceType)) {
            query.put("WorkspaceType", request.workspaceType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentWorkspace"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a paginated list of collaborative workspaces under the Alibaba Cloud account.</p>
     * 
     * @param request ListDataAgentWorkspaceRequest
     * @return ListDataAgentWorkspaceResponse
     */
    public ListDataAgentWorkspaceResponse listDataAgentWorkspace(ListDataAgentWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentWorkspaceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists all members in a workspace.</p>
     * 
     * @param request ListDataAgentWorkspaceMemberRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataAgentWorkspaceMemberResponse
     */
    public ListDataAgentWorkspaceMemberResponse listDataAgentWorkspaceMemberWithOptions(ListDataAgentWorkspaceMemberRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.order)) {
            query.put("Order", request.order);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            query.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchMemberId)) {
            query.put("SearchMemberId", request.searchMemberId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchRoleName)) {
            query.put("SearchRoleName", request.searchRoleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataAgentWorkspaceMember"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataAgentWorkspaceMemberResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists all members in a workspace.</p>
     * 
     * @param request ListDataAgentWorkspaceMemberRequest
     * @return ListDataAgentWorkspaceMemberResponse
     */
    public ListDataAgentWorkspaceMemberResponse listDataAgentWorkspaceMember(ListDataAgentWorkspaceMemberRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataAgentWorkspaceMemberWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of files uploaded by users in the data center. Only file types are supported. Database types are not supported.</p>
     * 
     * @param request ListDataCenterDatabaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataCenterDatabaseResponse
     */
    public ListDataCenterDatabaseResponse listDataCenterDatabaseWithOptions(ListDataCenterDatabaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callFrom)) {
            query.put("CallFrom", request.callFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.importType)) {
            query.put("ImportType", request.importType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("Language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataCenterDatabase"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataCenterDatabaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of files uploaded by users in the data center. Only file types are supported. Database types are not supported.</p>
     * 
     * @param request ListDataCenterDatabaseRequest
     * @return ListDataCenterDatabaseResponse
     */
    public ListDataCenterDatabaseResponse listDataCenterDatabase(ListDataCenterDatabaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataCenterDatabaseWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of user-uploaded tables from the data center, for file types only.</p>
     * 
     * @param request ListDataCenterTableRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDataCenterTableResponse
     */
    public ListDataCenterTableResponse listDataCenterTableWithOptions(ListDataCenterTableRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callFrom)) {
            query.put("CallFrom", request.callFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseName)) {
            query.put("DatabaseName", request.databaseName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.importType)) {
            query.put("ImportType", request.importType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceName)) {
            query.put("InstanceName", request.instanceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableName)) {
            query.put("TableName", request.tableName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDataCenterTable"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDataCenterTableResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of user-uploaded tables from the data center, for file types only.</p>
     * 
     * @param request ListDataCenterTableRequest
     * @return ListDataCenterTableResponse
     */
    public ListDataCenterTableResponse listDataCenterTable(ListDataCenterTableRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDataCenterTableWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of chunks.</p>
     * 
     * @param request ListDocumentChunksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDocumentChunksResponse
     */
    public ListDocumentChunksResponse listDocumentChunksWithOptions(ListDocumentChunksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chunkTitlePattern)) {
            body.put("ChunkTitlePattern", request.chunkTitlePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.documentName)) {
            body.put("DocumentName", request.documentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortFieldName)) {
            body.put("SortFieldName", request.sortFieldName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            body.put("SortOrder", request.sortOrder);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDocumentChunks"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDocumentChunksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of chunks.</p>
     * 
     * @param request ListDocumentChunksRequest
     * @return ListDocumentChunksResponse
     */
    public ListDocumentChunksResponse listDocumentChunks(ListDocumentChunksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDocumentChunksWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the documents in a knowledge base.</p>
     * 
     * @param request ListDocumentsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDocumentsResponse
     */
    public ListDocumentsResponse listDocumentsWithOptions(ListDocumentsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filters)) {
            body.put("Filters", request.filters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namePattern)) {
            body.put("NamePattern", request.namePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortFieldName)) {
            body.put("SortFieldName", request.sortFieldName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            body.put("SortOrder", request.sortOrder);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDocuments"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDocumentsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the documents in a knowledge base.</p>
     * 
     * @param request ListDocumentsRequest
     * @return ListDocumentsResponse
     */
    public ListDocumentsResponse listDocuments(ListDocumentsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listDocumentsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>ListFileUpload</p>
     * 
     * @param request ListFileUploadRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListFileUploadResponse
     */
    public ListFileUploadResponse listFileUploadWithOptions(ListFileUploadRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callFrom)) {
            query.put("CallFrom", request.callFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.downloadLinkExpire)) {
            query.put("DownloadLinkExpire", request.downloadLinkExpire);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileCategory)) {
            query.put("FileCategory", request.fileCategory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileFrom)) {
            query.put("FileFrom", request.fileFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileId)) {
            query.put("FileId", request.fileId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortColumn)) {
            query.put("SortColumn", request.sortColumn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortDirection)) {
            query.put("SortDirection", request.sortDirection);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListFileUpload"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListFileUploadResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>ListFileUpload</p>
     * 
     * @param request ListFileUploadRequest
     * @return ListFileUploadResponse
     */
    public ListFileUploadResponse listFileUpload(ListFileUploadRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listFileUploadWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Returns a paginated list of knowledge bases.</p>
     * 
     * @param request ListKnowledgeBasesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListKnowledgeBasesResponse
     */
    public ListKnowledgeBasesResponse listKnowledgeBasesWithOptions(ListKnowledgeBasesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filters)) {
            body.put("Filters", request.filters);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            body.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namePattern)) {
            body.put("NamePattern", request.namePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            body.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortFieldName)) {
            body.put("SortFieldName", request.sortFieldName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            body.put("SortOrder", request.sortOrder);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            body.put("Tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListKnowledgeBases"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListKnowledgeBasesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Returns a paginated list of knowledge bases.</p>
     * 
     * @param request ListKnowledgeBasesRequest
     * @return ListKnowledgeBasesResponse
     */
    public ListKnowledgeBasesResponse listKnowledgeBases(ListKnowledgeBasesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listKnowledgeBasesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the personal notification channel configurations of the current user in the current tenant, including channel status and bound identity information.</p>
     * 
     * @param request ListMyAgenticNotificationChannelConfigsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListMyAgenticNotificationChannelConfigsResponse
     */
    public ListMyAgenticNotificationChannelConfigsResponse listMyAgenticNotificationChannelConfigsWithOptions(ListMyAgenticNotificationChannelConfigsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            query.put("Channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListMyAgenticNotificationChannelConfigs"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListMyAgenticNotificationChannelConfigsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the personal notification channel configurations of the current user in the current tenant, including channel status and bound identity information.</p>
     * 
     * @param request ListMyAgenticNotificationChannelConfigsRequest
     * @return ListMyAgenticNotificationChannelConfigsResponse
     */
    public ListMyAgenticNotificationChannelConfigsResponse listMyAgenticNotificationChannelConfigs(ListMyAgenticNotificationChannelConfigsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listMyAgenticNotificationChannelConfigsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of OSSIE models.</p>
     * 
     * @param request ListOneMetaOssieModelsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOneMetaOssieModelsResponse
     */
    public ListOneMetaOssieModelsResponse listOneMetaOssieModelsWithOptions(ListOneMetaOssieModelsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableVectorSearch)) {
            query.put("EnableVectorSearch", request.enableVectorSearch);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOneMetaOssieModels"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOneMetaOssieModelsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of OSSIE models.</p>
     * 
     * @param request ListOneMetaOssieModelsRequest
     * @return ListOneMetaOssieModelsResponse
     */
    public ListOneMetaOssieModelsResponse listOneMetaOssieModels(ListOneMetaOssieModelsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listOneMetaOssieModelsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves SQL templates.</p>
     * 
     * @param request ListOneMetaSqlTemplatesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListOneMetaSqlTemplatesResponse
     */
    public ListOneMetaSqlTemplatesResponse listOneMetaSqlTemplatesWithOptions(ListOneMetaSqlTemplatesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableVectorSearch)) {
            query.put("EnableVectorSearch", request.enableVectorSearch);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            query.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuids)) {
            query.put("Uuids", request.uuids);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListOneMetaSqlTemplates"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListOneMetaSqlTemplatesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves SQL templates.</p>
     * 
     * @param request ListOneMetaSqlTemplatesRequest
     * @return ListOneMetaSqlTemplatesResponse
     */
    public ListOneMetaSqlTemplatesResponse listOneMetaSqlTemplates(ListOneMetaSqlTemplatesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listOneMetaSqlTemplatesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation lists the code files and directories at a specified path in a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists code files and directories at a specified path in a workspace.</p>
     * 
     * @param request ListWorkspaceCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListWorkspaceCodeResponse
     */
    public ListWorkspaceCodeResponse listWorkspaceCodeWithOptions(ListWorkspaceCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            query.put("Path", request.path);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListWorkspaceCode"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListWorkspaceCodeResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation lists the code files and directories at a specified path in a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Lists code files and directories at a specified path in a workspace.</p>
     * 
     * @param request ListWorkspaceCodeRequest
     * @return ListWorkspaceCodeResponse
     */
    public ListWorkspaceCodeResponse listWorkspaceCode(ListWorkspaceCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listWorkspaceCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a custom agent in a personal space or workspace.</p>
     * 
     * @param tmpReq ModifyCustomAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyCustomAgentResponse
     */
    public ModifyCustomAgentResponse modifyCustomAgentWithOptions(ModifyCustomAgentRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        ModifyCustomAgentShrinkRequest request = new ModifyCustomAgentShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.callbackConfig)) {
            request.callbackConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.callbackConfig, "CallbackConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.executionConfig)) {
            request.executionConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.executionConfig, "ExecutionConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.knowledgeConfigList)) {
            request.knowledgeConfigListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.knowledgeConfigList, "KnowledgeConfigList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.knowledgeSemanticConfigList)) {
            request.knowledgeSemanticConfigListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.knowledgeSemanticConfigList, "KnowledgeSemanticConfigList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.ontologyConfigList)) {
            request.ontologyConfigListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.ontologyConfigList, "OntologyConfigList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.recommendQuestionList)) {
            request.recommendQuestionListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.recommendQuestionList, "RecommendQuestionList", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.scheduleTaskConfig)) {
            request.scheduleTaskConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.scheduleTaskConfig, "ScheduleTaskConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.userSpecifiedSkillList)) {
            request.userSpecifiedSkillListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.userSpecifiedSkillList, "UserSpecifiedSkillList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callbackConfigShrink)) {
            query.put("CallbackConfig", request.callbackConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customAgentId)) {
            query.put("CustomAgentId", request.customAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataJson)) {
            query.put("DataJson", request.dataJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.executionConfigShrink)) {
            query.put("ExecutionConfig", request.executionConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instruction)) {
            query.put("Instruction", request.instruction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledge)) {
            query.put("Knowledge", request.knowledge);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeConfigListShrink)) {
            query.put("KnowledgeConfigList", request.knowledgeConfigListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeSemanticConfigListShrink)) {
            query.put("KnowledgeSemanticConfigList", request.knowledgeSemanticConfigListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ontologyConfigListShrink)) {
            query.put("OntologyConfigList", request.ontologyConfigListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recommendQuestionListShrink)) {
            query.put("RecommendQuestionList", request.recommendQuestionListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.relatedSessionId)) {
            query.put("RelatedSessionId", request.relatedSessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.scheduleTaskConfigShrink)) {
            query.put("ScheduleTaskConfig", request.scheduleTaskConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.textReportConfig)) {
            query.put("TextReportConfig", request.textReportConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userSpecifiedSkillListShrink)) {
            query.put("UserSpecifiedSkillList", request.userSpecifiedSkillListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webReportConfig)) {
            query.put("WebReportConfig", request.webReportConfig);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.webReportTheme)) {
            query.put("WebReportTheme", request.webReportTheme);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyCustomAgent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyCustomAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a custom agent in a personal space or workspace.</p>
     * 
     * @param request ModifyCustomAgentRequest
     * @return ModifyCustomAgentResponse
     */
    public ModifyCustomAgentResponse modifyCustomAgent(ModifyCustomAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyCustomAgentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Modifies the configuration of an MCP server.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the configuration of an MCP server.</p>
     * 
     * @param request ModifyDataAgentMcpRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyDataAgentMcpResponse
     */
    public ModifyDataAgentMcpResponse modifyDataAgentMcpWithOptions(ModifyDataAgentMcpRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enable)) {
            query.put("Enable", request.enable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endpoint)) {
            query.put("Endpoint", request.endpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.headers)) {
            query.put("Headers", request.headers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpServerId)) {
            query.put("McpServerId", request.mcpServerId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.needUidInHeader)) {
            query.put("NeedUidInHeader", request.needUidInHeader);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transportType)) {
            query.put("TransportType", request.transportType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyDataAgentMcp"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyDataAgentMcpResponse());
    }

    /**
     * <b>description</b> :
     * <p>Modifies the configuration of an MCP server.</p>
     * 
     * <b>summary</b> : 
     * <p>Modifies the configuration of an MCP server.</p>
     * 
     * @param request ModifyDataAgentMcpRequest
     * @return ModifyDataAgentMcpResponse
     */
    public ModifyDataAgentMcpResponse modifyDataAgentMcp(ModifyDataAgentMcpRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyDataAgentMcpWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the display name and description of a DataAgent theme. A null parameter value indicates that the corresponding field is not modified, and an empty string clears the field.</p>
     * 
     * @param request ModifyDataAgentThemeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyDataAgentThemeResponse
     */
    public ModifyDataAgentThemeResponse modifyDataAgentThemeWithOptions(ModifyDataAgentThemeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.themeId)) {
            query.put("ThemeId", request.themeId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.themeName)) {
            query.put("ThemeName", request.themeName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyDataAgentTheme"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyDataAgentThemeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the display name and description of a DataAgent theme. A null parameter value indicates that the corresponding field is not modified, and an empty string clears the field.</p>
     * 
     * @param request ModifyDataAgentThemeRequest
     * @return ModifyDataAgentThemeResponse
     */
    public ModifyDataAgentThemeResponse modifyDataAgentTheme(ModifyDataAgentThemeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyDataAgentThemeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Operate custom agents in personal spaces and workspaces.</p>
     * 
     * @param request OperateCustomAgentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return OperateCustomAgentResponse
     */
    public OperateCustomAgentResponse operateCustomAgentWithOptions(OperateCustomAgentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customAgentId)) {
            query.put("CustomAgentId", request.customAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.operateType)) {
            query.put("OperateType", request.operateType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OperateCustomAgent"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OperateCustomAgentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Operate custom agents in personal spaces and workspaces.</p>
     * 
     * @param request OperateCustomAgentRequest
     * @return OperateCustomAgentResponse
     */
    public OperateCustomAgentResponse operateCustomAgent(OperateCustomAgentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.operateCustomAgentWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Redeploys an Airflow instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Redeploy an Airflow instance</p>
     * 
     * @param request RedeployAirflowRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RedeployAirflowResponse
     */
    public RedeployAirflowResponse redeployAirflowWithOptions(RedeployAirflowRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.airflowId)) {
            query.put("AirflowId", request.airflowId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RedeployAirflow"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RedeployAirflowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Redeploys an Airflow instance.</p>
     * 
     * <b>summary</b> : 
     * <p>Redeploy an Airflow instance</p>
     * 
     * @param request RedeployAirflowRequest
     * @return RedeployAirflowResponse
     */
    public RedeployAirflowResponse redeployAirflow(RedeployAirflowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.redeployAirflowWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes a user from a workspace.</p>
     * 
     * @param request RemoveUserToDataAgentWorkspaceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveUserToDataAgentWorkspaceResponse
     */
    public RemoveUserToDataAgentWorkspaceResponse removeUserToDataAgentWorkspaceWithOptions(RemoveUserToDataAgentWorkspaceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memberId)) {
            query.put("MemberId", request.memberId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveUserToDataAgentWorkspace"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveUserToDataAgentWorkspaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes a user from a workspace.</p>
     * 
     * @param request RemoveUserToDataAgentWorkspaceRequest
     * @return RemoveUserToDataAgentWorkspaceResponse
     */
    public RemoveUserToDataAgentWorkspaceResponse removeUserToDataAgentWorkspace(RemoveUserToDataAgentWorkspaceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeUserToDataAgentWorkspaceWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Resets the Access Token of a specified data gateway. The associated Agent and name are retained, and only the plaintext Access Token is regenerated. The old Access Token becomes invalid immediately. The new plaintext Access Token is returned only once in this response. Store it securely right away. Only the creator of the Access Token can reset it, and only Access Tokens issued by the console (source=console) can be reset.</p>
     * 
     * @param request ResetAgenticApiKeyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ResetAgenticApiKeyResponse
     */
    public ResetAgenticApiKeyResponse resetAgenticApiKeyWithOptions(ResetAgenticApiKeyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expireAfterSeconds)) {
            query.put("ExpireAfterSeconds", request.expireAfterSeconds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.id)) {
            query.put("Id", request.id);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ResetAgenticApiKey"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ResetAgenticApiKeyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Resets the Access Token of a specified data gateway. The associated Agent and name are retained, and only the plaintext Access Token is regenerated. The old Access Token becomes invalid immediately. The new plaintext Access Token is returned only once in this response. Store it securely right away. Only the creator of the Access Token can reset it, and only Access Tokens issued by the console (source=console) can be reset.</p>
     * 
     * @param request ResetAgenticApiKeyRequest
     * @return ResetAgenticApiKeyResponse
     */
    public ResetAgenticApiKeyResponse resetAgenticApiKey(ResetAgenticApiKeyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.resetAgenticApiKeyWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Query a knowledge base</p>
     * 
     * @param request RetrieveKnowledgeBaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RetrieveKnowledgeBaseResponse
     */
    public RetrieveKnowledgeBaseResponse retrieveKnowledgeBaseWithOptions(RetrieveKnowledgeBaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filter)) {
            body.put("Filter", request.filter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hybridSearch)) {
            body.put("HybridSearch", request.hybridSearch);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.hybridSearchArgs)) {
            body.put("HybridSearchArgs", request.hybridSearchArgs);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeMetadataFields)) {
            body.put("IncludeMetadataFields", request.includeMetadataFields);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.includeVector)) {
            body.put("IncludeVector", request.includeVector);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.metrics)) {
            body.put("Metrics", request.metrics);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.offset)) {
            body.put("Offset", request.offset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderBy)) {
            body.put("OrderBy", request.orderBy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.query)) {
            body.put("Query", request.query);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recallWindow)) {
            body.put("RecallWindow", request.recallWindow);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rerankFactor)) {
            body.put("RerankFactor", request.rerankFactor);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.topK)) {
            body.put("TopK", request.topK);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RetrieveKnowledgeBase"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RetrieveKnowledgeBaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Query a knowledge base</p>
     * 
     * @param request RetrieveKnowledgeBaseRequest
     * @return RetrieveKnowledgeBaseResponse
     */
    public RetrieveKnowledgeBaseResponse retrieveKnowledgeBase(RetrieveKnowledgeBaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.retrieveKnowledgeBaseWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Publishes workspace code.</p>
     * 
     * <b>summary</b> : 
     * <p>Saves workspace code. If the file does not exist, a new file is automatically created.</p>
     * 
     * @param request SaveWorkspaceCodeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SaveWorkspaceCodeResponse
     */
    public SaveWorkspaceCodeResponse saveWorkspaceCodeWithOptions(SaveWorkspaceCodeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            body.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.force)) {
            body.put("Force", request.force);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.iac)) {
            body.put("Iac", request.iac);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mtime)) {
            body.put("Mtime", request.mtime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            body.put("Path", request.path);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.repo)) {
            body.put("Repo", request.repo);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SaveWorkspaceCode"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SaveWorkspaceCodeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Publishes workspace code.</p>
     * 
     * <b>summary</b> : 
     * <p>Saves workspace code. If the file does not exist, a new file is automatically created.</p>
     * 
     * @param request SaveWorkspaceCodeRequest
     * @return SaveWorkspaceCodeResponse
     */
    public SaveWorkspaceCodeResponse saveWorkspaceCode(SaveWorkspaceCodeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.saveWorkspaceCodeWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Searches for catalogs in Agentic DMS by keyword, catalog type, database type, or a list of catalog UUIDs, and returns paginated results.</p>
     * 
     * @param request SearchAgenticCatalogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SearchAgenticCatalogResponse
     */
    public SearchAgenticCatalogResponse searchAgenticCatalogWithOptions(SearchAgenticCatalogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogType)) {
            query.put("CatalogType", request.catalogType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuids)) {
            query.put("CatalogUuids", request.catalogUuids);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbType)) {
            query.put("DbType", request.dbType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SearchAgenticCatalog"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SearchAgenticCatalogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Searches for catalogs in Agentic DMS by keyword, catalog type, database type, or a list of catalog UUIDs, and returns paginated results.</p>
     * 
     * @param request SearchAgenticCatalogRequest
     * @return SearchAgenticCatalogResponse
     */
    public SearchAgenticCatalogResponse searchAgenticCatalog(SearchAgenticCatalogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.searchAgenticCatalogWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Searches for databases across catalogs by keyword. You can filter the results by the associated catalog, database type, and environment type. The results are paginated.</p>
     * 
     * @param request SearchAgenticDatabaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SearchAgenticDatabaseResponse
     */
    public SearchAgenticDatabaseResponse searchAgenticDatabaseWithOptions(SearchAgenticDatabaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbType)) {
            query.put("DbType", request.dbType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.envType)) {
            query.put("EnvType", request.envType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.searchKey)) {
            query.put("SearchKey", request.searchKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SearchAgenticDatabase"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SearchAgenticDatabaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Searches for databases across catalogs by keyword. You can filter the results by the associated catalog, database type, and environment type. The results are paginated.</p>
     * 
     * @param request SearchAgenticDatabaseRequest
     * @return SearchAgenticDatabaseResponse
     */
    public SearchAgenticDatabaseResponse searchAgenticDatabase(SearchAgenticDatabaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.searchAgenticDatabaseWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>The default value of message_type is primary. Set this parameter to additional or cancel when you need to append information or cancel the session.</li>
     * <li>The reply_to field specifies the agent message to which this message responds. The default value is 0.</li>
     * <li>The question field is required when message_type is set to additional.</li>
     * <li>You can use quoted_message to quote previous messages from the user.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends a user message to a specified session or cancels the session.</p>
     * 
     * @param tmpReq SendChatMessageRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SendChatMessageResponse
     */
    public SendChatMessageResponse sendChatMessageWithOptions(SendChatMessageRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        SendChatMessageShrinkRequest request = new SendChatMessageShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.dataSource)) {
            request.dataSourceShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.dataSource, "DataSource", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.dataSources)) {
            request.dataSourcesShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.dataSources, "DataSources", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.sessionConfig)) {
            request.sessionConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.sessionConfig, "SessionConfig", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.taskConfig)) {
            request.taskConfigShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.taskConfig, "TaskConfig", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.agentId)) {
            query.put("AgentId", request.agentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceShrink)) {
            query.put("DataSource", request.dataSourceShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourcesShrink)) {
            query.put("DataSources", request.dataSourcesShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.message)) {
            query.put("Message", request.message);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messageType)) {
            query.put("MessageType", request.messageType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.parentSessionId)) {
            query.put("ParentSessionId", request.parentSessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.question)) {
            query.put("Question", request.question);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.quotedMessage)) {
            query.put("QuotedMessage", request.quotedMessage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.replyTo)) {
            query.put("ReplyTo", request.replyTo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionConfigShrink)) {
            query.put("SessionConfig", request.sessionConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sessionId)) {
            query.put("SessionId", request.sessionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskConfigShrink)) {
            query.put("TaskConfig", request.taskConfigShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userOssBucket)) {
            query.put("UserOssBucket", request.userOssBucket);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SendChatMessage"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SendChatMessageResponse());
    }

    /**
     * <b>description</b> :
     * <h2>Request description</h2>
     * <ul>
     * <li>The default value of message_type is primary. Set this parameter to additional or cancel when you need to append information or cancel the session.</li>
     * <li>The reply_to field specifies the agent message to which this message responds. The default value is 0.</li>
     * <li>The question field is required when message_type is set to additional.</li>
     * <li>You can use quoted_message to quote previous messages from the user.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sends a user message to a specified session or cancels the session.</p>
     * 
     * @param request SendChatMessageRequest
     * @return SendChatMessageResponse
     */
    public SendChatMessageResponse sendChatMessage(SendChatMessageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.sendChatMessageWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Sets the default code deployment configuration for a workspace. This configuration includes the Git repository branch and the directories to exclude from deployment.</p>
     * 
     * <b>summary</b> : 
     * <p>Sets the code deployment configuration for a workspace. This is an asynchronous operation that returns a key. Use this key to query the operation\&quot;s status by calling the WorkspaceActionStatus operation.</p>
     * 
     * @param request SetWorkspaceCodePublishSettingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetWorkspaceCodePublishSettingResponse
     */
    public SetWorkspaceCodePublishSettingResponse setWorkspaceCodePublishSettingWithOptions(SetWorkspaceCodePublishSettingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("Config", request.config);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetWorkspaceCodePublishSetting"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetWorkspaceCodePublishSettingResponse());
    }

    /**
     * <b>description</b> :
     * <p>Sets the default code deployment configuration for a workspace. This configuration includes the Git repository branch and the directories to exclude from deployment.</p>
     * 
     * <b>summary</b> : 
     * <p>Sets the code deployment configuration for a workspace. This is an asynchronous operation that returns a key. Use this key to query the operation\&quot;s status by calling the WorkspaceActionStatus operation.</p>
     * 
     * @param request SetWorkspaceCodePublishSettingRequest
     * @return SetWorkspaceCodePublishSettingResponse
     */
    public SetWorkspaceCodePublishSettingResponse setWorkspaceCodePublishSetting(SetWorkspaceCodePublishSettingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setWorkspaceCodePublishSettingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Sets the workspace quota.</p>
     * 
     * <b>summary</b> : 
     * <p>Sets the workspace quota.</p>
     * 
     * @param request SetWorkspaceQuotaRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetWorkspaceQuotaResponse
     */
    public SetWorkspaceQuotaResponse setWorkspaceQuotaWithOptions(SetWorkspaceQuotaRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.autoPay)) {
            query.put("AutoPay", request.autoPay);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cuQuota)) {
            query.put("CuQuota", request.cuQuota);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.region)) {
            query.put("Region", request.region);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetWorkspaceQuota"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetWorkspaceQuotaResponse());
    }

    /**
     * <b>description</b> :
     * <p>Sets the workspace quota.</p>
     * 
     * <b>summary</b> : 
     * <p>Sets the workspace quota.</p>
     * 
     * @param request SetWorkspaceQuotaRequest
     * @return SetWorkspaceQuotaResponse
     */
    public SetWorkspaceQuotaResponse setWorkspaceQuota(SetWorkspaceQuotaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setWorkspaceQuotaWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Initiates an accuracy self-test task.</p>
     * 
     * <b>summary</b> : 
     * <p>Initiates an accuracy self-test task.</p>
     * 
     * @param request StartDataAgentAccuracyTestTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartDataAgentAccuracyTestTaskResponse
     */
    public StartDataAgentAccuracyTestTaskResponse startDataAgentAccuracyTestTaskWithOptions(StartDataAgentAccuracyTestTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestInsId)) {
            query.put("AccuracyTestInsId", request.accuracyTestInsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.csvFile)) {
            query.put("CsvFile", request.csvFile);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartDataAgentAccuracyTestTask"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartDataAgentAccuracyTestTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Initiates an accuracy self-test task.</p>
     * 
     * <b>summary</b> : 
     * <p>Initiates an accuracy self-test task.</p>
     * 
     * @param request StartDataAgentAccuracyTestTaskRequest
     * @return StartDataAgentAccuracyTestTaskResponse
     */
    public StartDataAgentAccuracyTestTaskResponse startDataAgentAccuracyTestTask(StartDataAgentAccuracyTestTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.startDataAgentAccuracyTestTaskWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Asynchronously starts MCP Server connectivity and tool list detection. The first call prompts you to wait one minute for resource provisioning. Subsequent calls return a temporary Session ID for polling the result.</p>
     * 
     * @param request StartListMcpServerToolsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return StartListMcpServerToolsResponse
     */
    public StartListMcpServerToolsResponse startListMcpServerToolsWithOptions(StartListMcpServerToolsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("Language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mcpServerUuid)) {
            query.put("McpServerUuid", request.mcpServerUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StartListMcpServerTools"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StartListMcpServerToolsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Asynchronously starts MCP Server connectivity and tool list detection. The first call prompts you to wait one minute for resource provisioning. Subsequent calls return a temporary Session ID for polling the result.</p>
     * 
     * @param request StartListMcpServerToolsRequest
     * @return StartListMcpServerToolsResponse
     */
    public StartListMcpServerToolsResponse startListMcpServerTools(StartListMcpServerToolsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.startListMcpServerToolsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Stops an accuracy self-test task.</p>
     * 
     * <b>summary</b> : 
     * <p>Stops an accuracy self-test task.</p>
     * 
     * @param request StopDataAgentAccuracyTestTaskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return StopDataAgentAccuracyTestTaskResponse
     */
    public StopDataAgentAccuracyTestTaskResponse stopDataAgentAccuracyTestTaskWithOptions(StopDataAgentAccuracyTestTaskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestTaskId)) {
            query.put("AccuracyTestTaskId", request.accuracyTestTaskId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "StopDataAgentAccuracyTestTask"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new StopDataAgentAccuracyTestTaskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Stops an accuracy self-test task.</p>
     * 
     * <b>summary</b> : 
     * <p>Stops an accuracy self-test task.</p>
     * 
     * @param request StopDataAgentAccuracyTestTaskRequest
     * @return StopDataAgentAccuracyTestTaskResponse
     */
    public StopDataAgentAccuracyTestTaskResponse stopDataAgentAccuracyTestTask(StopDataAgentAccuracyTestTaskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.stopDataAgentAccuracyTestTaskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Validates only the connection information passed in the current request without creating or modifying a data source. When testing an existing data source, you can pass DataSourceUuid to reuse the saved password.</p>
     * 
     * <b>summary</b> : 
     * <p>Tests whether the network and authentication information of a data source are available.</p>
     * 
     * @param request TestAgenticDataSourceConnectionRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TestAgenticDataSourceConnectionResponse
     */
    public TestAgenticDataSourceConnectionResponse testAgenticDataSourceConnectionWithOptions(TestAgenticDataSourceConnectionRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adbSparkResourceGroup)) {
            query.put("AdbSparkResourceGroup", request.adbSparkResourceGroup);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alias)) {
            query.put("Alias", request.alias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authAccount)) {
            query.put("AuthAccount", request.authAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authPassword)) {
            query.put("AuthPassword", request.authPassword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authType)) {
            query.put("AuthType", request.authType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.catalogName)) {
            query.put("CatalogName", request.catalogName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceUuid)) {
            query.put("DataSourceUuid", request.dataSourceUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbType)) {
            query.put("DbType", request.dbType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.envType)) {
            query.put("EnvType", request.envType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.host)) {
            query.put("Host", request.host);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceResourceId)) {
            query.put("InstanceResourceId", request.instanceResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceSource)) {
            query.put("InstanceSource", request.instanceSource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kmsSecret)) {
            query.put("KmsSecret", request.kmsSecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.port)) {
            query.put("Port", request.port);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleArn)) {
            query.put("RoleArn", request.roleArn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            query.put("Schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.snowflakeRole)) {
            query.put("SnowflakeRole", request.snowflakeRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.snowflakeWarehouse)) {
            query.put("SnowflakeWarehouse", request.snowflakeWarehouse);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.syncAlias)) {
            query.put("SyncAlias", request.syncAlias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useSsl)) {
            query.put("UseSsl", request.useSsl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vSwitchId)) {
            query.put("VSwitchId", request.vSwitchId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("VpcId", request.vpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneId)) {
            query.put("ZoneId", request.zoneId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TestAgenticDataSourceConnection"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TestAgenticDataSourceConnectionResponse());
    }

    /**
     * <b>description</b> :
     * <p>Validates only the connection information passed in the current request without creating or modifying a data source. When testing an existing data source, you can pass DataSourceUuid to reuse the saved password.</p>
     * 
     * <b>summary</b> : 
     * <p>Tests whether the network and authentication information of a data source are available.</p>
     * 
     * @param request TestAgenticDataSourceConnectionRequest
     * @return TestAgenticDataSourceConnectionResponse
     */
    public TestAgenticDataSourceConnectionResponse testAgenticDataSourceConnection(TestAgenticDataSourceConnectionRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.testAgenticDataSourceConnectionWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Only the parameters passed in the current request are modified. Unpassed parameters remain unchanged. The data source type cannot be modified.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the connection, authentication, or display information of an existing data source.</p>
     * 
     * @param request UpdateAgenticDataSourceRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAgenticDataSourceResponse
     */
    public UpdateAgenticDataSourceResponse updateAgenticDataSourceWithOptions(UpdateAgenticDataSourceRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.adbSparkResourceGroup)) {
            query.put("AdbSparkResourceGroup", request.adbSparkResourceGroup);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.alias)) {
            query.put("Alias", request.alias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authAccount)) {
            query.put("AuthAccount", request.authAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authPassword)) {
            query.put("AuthPassword", request.authPassword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.authType)) {
            query.put("AuthType", request.authType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.catalogName)) {
            query.put("CatalogName", request.catalogName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.createMode)) {
            query.put("CreateMode", request.createMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataSourceUuid)) {
            query.put("DataSourceUuid", request.dataSourceUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dbType)) {
            query.put("DbType", request.dbType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.envType)) {
            query.put("EnvType", request.envType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.host)) {
            query.put("Host", request.host);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.instanceResourceId)) {
            query.put("InstanceResourceId", request.instanceResourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kmsSecret)) {
            query.put("KmsSecret", request.kmsSecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.policyId)) {
            query.put("PolicyId", request.policyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.port)) {
            query.put("Port", request.port);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleArn)) {
            query.put("RoleArn", request.roleArn);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            query.put("Schema", request.schema);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.snowflakeRole)) {
            query.put("SnowflakeRole", request.snowflakeRole);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.snowflakeWarehouse)) {
            query.put("SnowflakeWarehouse", request.snowflakeWarehouse);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.syncAlias)) {
            query.put("SyncAlias", request.syncAlias);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.useSsl)) {
            query.put("UseSsl", request.useSsl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vSwitchId)) {
            query.put("VSwitchId", request.vSwitchId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vpcId)) {
            query.put("VpcId", request.vpcId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zoneId)) {
            query.put("ZoneId", request.zoneId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAgenticDataSource"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAgenticDataSourceResponse());
    }

    /**
     * <b>description</b> :
     * <p>Only the parameters passed in the current request are modified. Unpassed parameters remain unchanged. The data source type cannot be modified.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the connection, authentication, or display information of an existing data source.</p>
     * 
     * @param request UpdateAgenticDataSourceRequest
     * @return UpdateAgenticDataSourceResponse
     */
    public UpdateAgenticDataSourceResponse updateAgenticDataSource(UpdateAgenticDataSourceRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateAgenticDataSourceWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Creates an Airflow instance in a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of an Airflow instance.</p>
     * 
     * @param tmpReq UpdateAirflowRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAirflowResponse
     */
    public UpdateAirflowResponse updateAirflowWithOptions(UpdateAirflowRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UpdateAirflowShrinkRequest request = new UpdateAirflowShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.dataMountInfoList)) {
            request.dataMountInfoListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.dataMountInfoList, "DataMountInfoList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.airflowId)) {
            query.put("AirflowId", request.airflowId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.airflowName)) {
            query.put("AirflowName", request.airflowName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appSpec)) {
            query.put("AppSpec", request.appSpec);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientToken)) {
            query.put("ClientToken", request.clientToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dagsDir)) {
            query.put("DagsDir", request.dagsDir);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataMountInfoListShrink)) {
            query.put("DataMountInfoList", request.dataMountInfoListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableLineage)) {
            query.put("EnableLineage", request.enableLineage);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableServerless)) {
            query.put("EnableServerless", request.enableServerless);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gracefulShutdownTimeout)) {
            query.put("GracefulShutdownTimeout", request.gracefulShutdownTimeout);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lineageReplicas)) {
            query.put("LineageReplicas", request.lineageReplicas);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lineageSpec)) {
            query.put("LineageSpec", request.lineageSpec);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pluginsDir)) {
            query.put("PluginsDir", request.pluginsDir);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.requirementFile)) {
            query.put("RequirementFile", request.requirementFile);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startupFile)) {
            query.put("StartupFile", request.startupFile);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workerServerlessReplicas)) {
            query.put("WorkerServerlessReplicas", request.workerServerlessReplicas);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAirflow"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAirflowResponse());
    }

    /**
     * <b>description</b> :
     * <p>Creates an Airflow instance in a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the information of an Airflow instance.</p>
     * 
     * @param request UpdateAirflowRequest
     * @return UpdateAirflowResponse
     */
    public UpdateAirflowResponse updateAirflow(UpdateAirflowRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateAirflowWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Updates an accuracy test item.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the content of an accuracy test item.</p>
     * 
     * @param request UpdateDataAgentAccuracyTestRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDataAgentAccuracyTestResponse
     */
    public UpdateDataAgentAccuracyTestResponse updateDataAgentAccuracyTestWithOptions(UpdateDataAgentAccuracyTestRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accuracyTestInsId)) {
            query.put("AccuracyTestInsId", request.accuracyTestInsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerAgentId)) {
            query.put("CustomerAgentId", request.customerAgentId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dataset)) {
            query.put("Dataset", request.dataset);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.datasource)) {
            query.put("Datasource", request.datasource);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.desc)) {
            query.put("Desc", request.desc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.dmsUnit)) {
            query.put("DmsUnit", request.dmsUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.evaluationPrompt)) {
            query.put("EvaluationPrompt", request.evaluationPrompt);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileId)) {
            query.put("FileId", request.fileId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxConcurrent)) {
            query.put("MaxConcurrent", request.maxConcurrent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.mode)) {
            query.put("Mode", request.mode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.needDelete)) {
            query.put("NeedDelete", request.needDelete);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataAgentAccuracyTest"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDataAgentAccuracyTestResponse());
    }

    /**
     * <b>description</b> :
     * <p>Updates an accuracy test item.</p>
     * 
     * <b>summary</b> : 
     * <p>Updates the content of an accuracy test item.</p>
     * 
     * @param request UpdateDataAgentAccuracyTestRequest
     * @return UpdateDataAgentAccuracyTestResponse
     */
    public UpdateDataAgentAccuracyTestResponse updateDataAgentAccuracyTest(UpdateDataAgentAccuracyTestRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDataAgentAccuracyTestWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the memory of a DataAgent.</p>
     * 
     * @param request UpdateDataAgentMemoryRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDataAgentMemoryResponse
     */
    public UpdateDataAgentMemoryResponse updateDataAgentMemoryWithOptions(UpdateDataAgentMemoryRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.content)) {
            query.put("Content", request.content);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fromId)) {
            query.put("FromId", request.fromId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memFrom)) {
            query.put("MemFrom", request.memFrom);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.uuid)) {
            query.put("Uuid", request.uuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataAgentMemory"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDataAgentMemoryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the memory of a DataAgent.</p>
     * 
     * @param request UpdateDataAgentMemoryRequest
     * @return UpdateDataAgentMemoryResponse
     */
    public UpdateDataAgentMemoryResponse updateDataAgentMemory(UpdateDataAgentMemoryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDataAgentMemoryWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the information of a workspace.</p>
     * 
     * @param request UpdateDataAgentSpaceInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDataAgentSpaceInfoResponse
     */
    public UpdateDataAgentSpaceInfoResponse updateDataAgentSpaceInfoWithOptions(UpdateDataAgentSpaceInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            query.put("Config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isSessionShareEnabled)) {
            query.put("IsSessionShareEnabled", request.isSessionShareEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceDesc)) {
            query.put("WorkspaceDesc", request.workspaceDesc);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceName)) {
            query.put("WorkspaceName", request.workspaceName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataAgentSpaceInfo"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDataAgentSpaceInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the information of a workspace.</p>
     * 
     * @param request UpdateDataAgentSpaceInfoRequest
     * @return UpdateDataAgentSpaceInfoResponse
     */
    public UpdateDataAgentSpaceInfoResponse updateDataAgentSpaceInfo(UpdateDataAgentSpaceInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDataAgentSpaceInfoWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Changes the role of a workspace member.</p>
     * 
     * @param request UpdateDataAgentWorkspaceMemberRoleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDataAgentWorkspaceMemberRoleResponse
     */
    public UpdateDataAgentWorkspaceMemberRoleResponse updateDataAgentWorkspaceMemberRoleWithOptions(UpdateDataAgentWorkspaceMemberRoleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.DMSUnit)) {
            query.put("DMSUnit", request.DMSUnit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.memberId)) {
            query.put("MemberId", request.memberId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleName)) {
            query.put("RoleName", request.roleName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDataAgentWorkspaceMemberRole"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDataAgentWorkspaceMemberRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Changes the role of a workspace member.</p>
     * 
     * @param request UpdateDataAgentWorkspaceMemberRoleRequest
     * @return UpdateDataAgentWorkspaceMemberRoleResponse
     */
    public UpdateDataAgentWorkspaceMemberRoleResponse updateDataAgentWorkspaceMemberRole(UpdateDataAgentWorkspaceMemberRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDataAgentWorkspaceMemberRoleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the description of a document.</p>
     * 
     * @param request UpdateDocumentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateDocumentResponse
     */
    public UpdateDocumentResponse updateDocumentWithOptions(UpdateDocumentRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.documentName)) {
            body.put("DocumentName", request.documentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newDescription)) {
            body.put("NewDescription", request.newDescription);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateDocument"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateDocumentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the description of a document.</p>
     * 
     * @param request UpdateDocumentRequest
     * @return UpdateDocumentResponse
     */
    public UpdateDocumentResponse updateDocument(UpdateDocumentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateDocumentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a knowledge base.</p>
     * 
     * @param request UpdateKnowledgeBaseRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateKnowledgeBaseResponse
     */
    public UpdateKnowledgeBaseResponse updateKnowledgeBaseWithOptions(UpdateKnowledgeBaseRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            query.put("KbUuid", request.kbUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateKnowledgeBase"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateKnowledgeBaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a knowledge base.</p>
     * 
     * @param request UpdateKnowledgeBaseRequest
     * @return UpdateKnowledgeBaseResponse
     */
    public UpdateKnowledgeBaseResponse updateKnowledgeBase(UpdateKnowledgeBaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateKnowledgeBaseWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the notification channel switch or Lark account binding information for the current user.</p>
     * 
     * @param request UpdateMyAgenticNotificationChannelConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateMyAgenticNotificationChannelConfigResponse
     */
    public UpdateMyAgenticNotificationChannelConfigResponse updateMyAgenticNotificationChannelConfigWithOptions(UpdateMyAgenticNotificationChannelConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.channel)) {
            body.put("Channel", request.channel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("Config", request.config);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enabled)) {
            body.put("Enabled", request.enabled);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateMyAgenticNotificationChannelConfig"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateMyAgenticNotificationChannelConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the notification channel switch or Lark account binding information for the current user.</p>
     * 
     * @param request UpdateMyAgenticNotificationChannelConfigRequest
     * @return UpdateMyAgenticNotificationChannelConfigResponse
     */
    public UpdateMyAgenticNotificationChannelConfigResponse updateMyAgenticNotificationChannelConfig(UpdateMyAgenticNotificationChannelConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateMyAgenticNotificationChannelConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an SQL template.</p>
     * 
     * @param request UpdateOneMetaOssieModelRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOneMetaOssieModelResponse
     */
    public UpdateOneMetaOssieModelResponse updateOneMetaOssieModelWithOptions(UpdateOneMetaOssieModelRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.docFormat)) {
            query.put("DocFormat", request.docFormat);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.document)) {
            query.put("Document", request.document);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeUuid)) {
            query.put("KnowledgeUuid", request.knowledgeUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOneMetaOssieModel"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOneMetaOssieModelResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an SQL template.</p>
     * 
     * @param request UpdateOneMetaOssieModelRequest
     * @return UpdateOneMetaOssieModelResponse
     */
    public UpdateOneMetaOssieModelResponse updateOneMetaOssieModel(UpdateOneMetaOssieModelRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateOneMetaOssieModelWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an SQL template.</p>
     * 
     * @param request UpdateOneMetaSqlTemplateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateOneMetaSqlTemplateResponse
     */
    public UpdateOneMetaSqlTemplateResponse updateOneMetaSqlTemplateWithOptions(UpdateOneMetaSqlTemplateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogUuid)) {
            query.put("CatalogUuid", request.catalogUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.databaseUuid)) {
            query.put("DatabaseUuid", request.databaseUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.expr)) {
            query.put("Expr", request.expr);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.knowledgeUuid)) {
            query.put("KnowledgeUuid", request.knowledgeUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sqlParams)) {
            query.put("SqlParams", request.sqlParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.title)) {
            query.put("Title", request.title);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateOneMetaSqlTemplate"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateOneMetaSqlTemplateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates an SQL template.</p>
     * 
     * @param request UpdateOneMetaSqlTemplateRequest
     * @return UpdateOneMetaSqlTemplateResponse
     */
    public UpdateOneMetaSqlTemplateResponse updateOneMetaSqlTemplate(UpdateOneMetaSqlTemplateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateOneMetaSqlTemplateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Uploads a document to a knowledge base.</p>
     * 
     * @param tmpReq UploadDocumentRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UploadDocumentResponse
     */
    public UploadDocumentResponse uploadDocumentWithOptions(UploadDocumentRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UploadDocumentShrinkRequest request = new UploadDocumentShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.separators)) {
            request.separatorsShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.separators, "Separators", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chunkOverlap)) {
            body.put("ChunkOverlap", request.chunkOverlap);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chunkSize)) {
            body.put("ChunkSize", request.chunkSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.documentLoaderName)) {
            body.put("DocumentLoaderName", request.documentLoaderName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fileName)) {
            body.put("FileName", request.fileName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.location)) {
            body.put("Location", request.location);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.separatorsShrink)) {
            body.put("Separators", request.separatorsShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.splitterModel)) {
            body.put("SplitterModel", request.splitterModel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.textSplitterName)) {
            body.put("TextSplitterName", request.textSplitterName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vlEnhance)) {
            body.put("VlEnhance", request.vlEnhance);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.zhTitleEnhance)) {
            body.put("ZhTitleEnhance", request.zhTitleEnhance);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UploadDocument"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UploadDocumentResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Uploads a document to a knowledge base.</p>
     * 
     * @param request UploadDocumentRequest
     * @return UploadDocumentResponse
     */
    public UploadDocumentResponse uploadDocument(UploadDocumentRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.uploadDocumentWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Upserts document chunks into a knowledge base.</p>
     * 
     * @param request UpsertDocumentChunksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpsertDocumentChunksResponse
     */
    public UpsertDocumentChunksResponse upsertDocumentChunksWithOptions(UpsertDocumentChunksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chunks)) {
            body.put("Chunks", request.chunks);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.documentName)) {
            body.put("DocumentName", request.documentName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kbUuid)) {
            body.put("KbUuid", request.kbUuid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpsertDocumentChunks"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpsertDocumentChunksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Upserts document chunks into a knowledge base.</p>
     * 
     * @param request UpsertDocumentChunksRequest
     * @return UpsertDocumentChunksResponse
     */
    public UpsertDocumentChunksResponse upsertDocumentChunks(UpsertDocumentChunksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.upsertDocumentChunksWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Pass the <code>key</code> to view the execution log of the corresponding asynchronous task. Use this API for troubleshooting.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the log of an asynchronous task in a workspace.</p>
     * 
     * @param request WorkspaceActionLogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return WorkspaceActionLogResponse
     */
    public WorkspaceActionLogResponse workspaceActionLogWithOptions(WorkspaceActionLogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.key)) {
            query.put("Key", request.key);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "WorkspaceActionLog"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new WorkspaceActionLogResponse());
    }

    /**
     * <b>description</b> :
     * <p>Pass the <code>key</code> to view the execution log of the corresponding asynchronous task. Use this API for troubleshooting.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the log of an asynchronous task in a workspace.</p>
     * 
     * @param request WorkspaceActionLogRequest
     * @return WorkspaceActionLogResponse
     */
    public WorkspaceActionLogResponse workspaceActionLog(WorkspaceActionLogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.workspaceActionLogWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Provide the key returned by an asynchronous action, such as a deployment, to retrieve the task\&quot;s status.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status of an asynchronous task in a workspace. Operations such as a deployment return a key. Call this operation with the key to retrieve the task\&quot;s status.</p>
     * 
     * @param request WorkspaceActionStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return WorkspaceActionStatusResponse
     */
    public WorkspaceActionStatusResponse workspaceActionStatusWithOptions(WorkspaceActionStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.key)) {
            query.put("Key", request.key);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "WorkspaceActionStatus"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new WorkspaceActionStatusResponse());
    }

    /**
     * <b>description</b> :
     * <p>Provide the key returned by an asynchronous action, such as a deployment, to retrieve the task\&quot;s status.</p>
     * 
     * <b>summary</b> : 
     * <p>Queries the status of an asynchronous task in a workspace. Operations such as a deployment return a key. Call this operation with the key to retrieve the task\&quot;s status.</p>
     * 
     * @param request WorkspaceActionStatusRequest
     * @return WorkspaceActionStatusResponse
     */
    public WorkspaceActionStatusResponse workspaceActionStatus(WorkspaceActionStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.workspaceActionStatusWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Deploys the code in a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>This asynchronous API returns a key. Use this key to query the WorkspaceActionStatus API for the code deployment status.</p>
     * 
     * @param request WorkspaceCodePublishRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return WorkspaceCodePublishResponse
     */
    public WorkspaceCodePublishResponse workspaceCodePublishWithOptions(WorkspaceCodePublishRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.workspaceId)) {
            query.put("WorkspaceId", request.workspaceId);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.config)) {
            body.put("Config", request.config);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "WorkspaceCodePublish"),
            new TeaPair("version", "2025-04-14"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new WorkspaceCodePublishResponse());
    }

    /**
     * <b>description</b> :
     * <p>Deploys the code in a workspace.</p>
     * 
     * <b>summary</b> : 
     * <p>This asynchronous API returns a key. Use this key to query the WorkspaceActionStatus API for the code deployment status.</p>
     * 
     * @param request WorkspaceCodePublishRequest
     * @return WorkspaceCodePublishResponse
     */
    public WorkspaceCodePublishResponse workspaceCodePublish(WorkspaceCodePublishRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.workspaceCodePublishWithOptions(request, runtime);
    }
}
