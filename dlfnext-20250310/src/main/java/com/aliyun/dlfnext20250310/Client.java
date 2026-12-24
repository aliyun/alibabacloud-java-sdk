// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310;

import com.aliyun.tea.*;
import com.aliyun.dlfnext20250310.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "DlfNext";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("dlfnext", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <b>summary</b> : 
     * <p>Updates the data catalog.</p>
     * 
     * @param request AlterCatalogRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterCatalogResponse
     */
    public AlterCatalogResponse alterCatalogWithOptions(String catalog, AlterCatalogRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.removals)) {
            body.put("removals", request.removals);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.updates)) {
            body.put("updates", request.updates);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterCatalog"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs/" + com.aliyun.openapiutil.Client.getEncodeParam(catalog) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterCatalogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the data catalog.</p>
     * 
     * @param request AlterCatalogRequest
     * @return AlterCatalogResponse
     */
    public AlterCatalogResponse alterCatalog(String catalog, AlterCatalogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterCatalogWithOptions(catalog, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a database.</p>
     * 
     * @param request AlterDatabaseRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterDatabaseResponse
     */
    public AlterDatabaseResponse alterDatabaseWithOptions(String catalogId, String database, AlterDatabaseRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.removals)) {
            body.put("removals", request.removals);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.updates)) {
            body.put("updates", request.updates);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterDatabase"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterDatabaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a database.</p>
     * 
     * @param request AlterDatabaseRequest
     * @return AlterDatabaseResponse
     */
    public AlterDatabaseResponse alterDatabase(String catalogId, String database, AlterDatabaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterDatabaseWithOptions(catalogId, database, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Performs an asynchronous commit for a restore (TO_RESTORE) or storage class transform (TO_STANDARD, TO_IA, TO_ARCHIVE, or TO_COLD_ARCHIVE) action for a specified registered partition.
     * For automatic transitions between hot and cold partitions, configure lifecycle rules in the console to automatically execute them. This operation is primarily used to manually restore cold archive or archive partitions on demand before reading, or to occasionally adjust the storage class of a single partition.
     * If a partition was transitioned to archive or cold archive less than 2 days ago and requires early restoration, invoke RefreshPartitionStorage to confirm that archiving is complete (storageRefreshStatus is CONFIRMED) before initiating the restore.</p>
     * 
     * <b>summary</b> : 
     * <p>Transitions the storage class of a specified partition or restores the partition.</p>
     * 
     * @param request AlterPartitionStorageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterPartitionStorageResponse
     */
    public AlterPartitionStorageResponse alterPartitionStorageWithOptions(String catalogId, String database, String table, AlterPartitionStorageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.partitionName)) {
            body.put("partitionName", request.partitionName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageAction)) {
            body.put("storageAction", request.storageAction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageActionParams)) {
            body.put("storageActionParams", request.storageActionParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageClass)) {
            body.put("storageClass", request.storageClass);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterPartitionStorage"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/partitions/storage"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterPartitionStorageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Performs an asynchronous commit for a restore (TO_RESTORE) or storage class transform (TO_STANDARD, TO_IA, TO_ARCHIVE, or TO_COLD_ARCHIVE) action for a specified registered partition.
     * For automatic transitions between hot and cold partitions, configure lifecycle rules in the console to automatically execute them. This operation is primarily used to manually restore cold archive or archive partitions on demand before reading, or to occasionally adjust the storage class of a single partition.
     * If a partition was transitioned to archive or cold archive less than 2 days ago and requires early restoration, invoke RefreshPartitionStorage to confirm that archiving is complete (storageRefreshStatus is CONFIRMED) before initiating the restore.</p>
     * 
     * <b>summary</b> : 
     * <p>Transitions the storage class of a specified partition or restores the partition.</p>
     * 
     * @param request AlterPartitionStorageRequest
     * @return AlterPartitionStorageResponse
     */
    public AlterPartitionStorageResponse alterPartitionStorage(String catalogId, String database, String table, AlterPartitionStorageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterPartitionStorageWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a receiver.</p>
     * 
     * @param request AlterReceiverRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterReceiverResponse
     */
    public AlterReceiverResponse alterReceiverWithOptions(String receiver, AlterReceiverRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comment)) {
            body.put("comment", request.comment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.receiverName)) {
            body.put("receiverName", request.receiverName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterReceiver"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/receivers/" + com.aliyun.openapiutil.Client.getEncodeParam(receiver) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterReceiverResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a receiver.</p>
     * 
     * @param request AlterReceiverRequest
     * @return AlterReceiverResponse
     */
    public AlterReceiverResponse alterReceiver(String receiver, AlterReceiverRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterReceiverWithOptions(receiver, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a share.</p>
     * 
     * @param request AlterShareRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterShareResponse
     */
    public AlterShareResponse alterShareWithOptions(String share, AlterShareRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comment)) {
            body.put("comment", request.comment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableWrite)) {
            body.put("enableWrite", request.enableWrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shareName)) {
            body.put("shareName", request.shareName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterShare"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/" + com.aliyun.openapiutil.Client.getEncodeParam(share) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterShareResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a share.</p>
     * 
     * @param request AlterShareRequest
     * @return AlterShareResponse
     */
    public AlterShareResponse alterShare(String share, AlterShareRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterShareWithOptions(share, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the receivers in a share.</p>
     * 
     * @param request AlterShareReceiversRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterShareReceiversResponse
     */
    public AlterShareReceiversResponse alterShareReceiversWithOptions(String share, AlterShareReceiversRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.addedReceivers)) {
            body.put("addedReceivers", request.addedReceivers);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.removedReceivers)) {
            body.put("removedReceivers", request.removedReceivers);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterShareReceivers"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/" + com.aliyun.openapiutil.Client.getEncodeParam(share) + "/receivers"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterShareReceiversResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the receivers in a share.</p>
     * 
     * @param request AlterShareReceiversRequest
     * @return AlterShareReceiversResponse
     */
    public AlterShareReceiversResponse alterShareReceivers(String share, AlterShareReceiversRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterShareReceiversWithOptions(share, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies shared resources.</p>
     * 
     * @param request AlterShareResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterShareResourcesResponse
     */
    public AlterShareResourcesResponse alterShareResourcesWithOptions(String share, AlterShareResourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogId)) {
            body.put("catalogId", request.catalogId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shareResourceList)) {
            body.put("shareResourceList", request.shareResourceList);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterShareResources"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/" + com.aliyun.openapiutil.Client.getEncodeParam(share) + "/resources"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterShareResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies shared resources.</p>
     * 
     * @param request AlterShareResourcesRequest
     * @return AlterShareResourcesResponse
     */
    public AlterShareResourcesResponse alterShareResources(String share, AlterShareResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterShareResourcesWithOptions(share, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates table information in the data lake by name.</p>
     * 
     * @param request AlterTableRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterTableResponse
     */
    public AlterTableResponse alterTableWithOptions(String catalogId, String database, String table, AlterTableRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.changes)) {
            body.put("changes", request.changes);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterTable"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + ""),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterTableResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates table information in the data lake by name.</p>
     * 
     * @param request AlterTableRequest
     * @return AlterTableResponse
     */
    public AlterTableResponse alterTable(String catalogId, String database, String table, AlterTableRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterTableWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Changes the table schema.</p>
     * 
     * @param request AlterTableSchemaRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterTableSchemaResponse
     */
    public AlterTableSchemaResponse alterTableSchemaWithOptions(String catalogId, String database, String table, AlterTableSchemaRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            body.put("schema", request.schema);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterTableSchema"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/schema"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterTableSchemaResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Changes the table schema.</p>
     * 
     * @param request AlterTableSchemaRequest
     * @return AlterTableSchemaResponse
     */
    public AlterTableSchemaResponse alterTableSchema(String catalogId, String database, String table, AlterTableSchemaRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterTableSchemaWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Submits a restore or storage class conversion action for a non-partitioned table. Valid actions include TO_RESTORE, TO_STANDARD, TO_IA, TO_ARCHIVE, and TO_COLD_ARCHIVE. If the table was converted to Archive or Cold Archive less than 2 days ago and needs to be restored in advance, call RefreshTableStorage to confirm that the archiving is complete (storageRefreshStatus is CONFIRMED) before initiating the restore.</p>
     * 
     * <b>summary</b> : 
     * <p>Converts the storage class of a specified non-partitioned table or restores the table.</p>
     * 
     * @param request AlterTableStorageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return AlterTableStorageResponse
     */
    public AlterTableStorageResponse alterTableStorageWithOptions(String catalogId, String database, String table, AlterTableStorageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.storageAction)) {
            body.put("storageAction", request.storageAction);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageActionParams)) {
            body.put("storageActionParams", request.storageActionParams);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageClass)) {
            body.put("storageClass", request.storageClass);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AlterTableStorage"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/storage"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AlterTableStorageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Submits a restore or storage class conversion action for a non-partitioned table. Valid actions include TO_RESTORE, TO_STANDARD, TO_IA, TO_ARCHIVE, and TO_COLD_ARCHIVE. If the table was converted to Archive or Cold Archive less than 2 days ago and needs to be restored in advance, call RefreshTableStorage to confirm that the archiving is complete (storageRefreshStatus is CONFIRMED) before initiating the restore.</p>
     * 
     * <b>summary</b> : 
     * <p>Converts the storage class of a specified non-partitioned table or restores the table.</p>
     * 
     * @param request AlterTableStorageRequest
     * @return AlterTableStorageResponse
     */
    public AlterTableStorageResponse alterTableStorage(String catalogId, String database, String table, AlterTableStorageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.alterTableStorageWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Grants permissions in batches.</p>
     * 
     * @param request BatchGrantPermissionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchGrantPermissionsResponse
     */
    public BatchGrantPermissionsResponse batchGrantPermissionsWithOptions(String catalogId, BatchGrantPermissionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.permissions)) {
            body.put("permissions", request.permissions);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchGrantPermissions"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/permissions/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/batchgrant"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchGrantPermissionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Grants permissions in batches.</p>
     * 
     * @param request BatchGrantPermissionsRequest
     * @return BatchGrantPermissionsResponse
     */
    public BatchGrantPermissionsResponse batchGrantPermissions(String catalogId, BatchGrantPermissionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchGrantPermissionsWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes authorizations in batches.</p>
     * 
     * @param request BatchRevokePermissionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return BatchRevokePermissionsResponse
     */
    public BatchRevokePermissionsResponse batchRevokePermissionsWithOptions(String catalogId, BatchRevokePermissionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.permissions)) {
            body.put("permissions", request.permissions);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BatchRevokePermissions"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/permissions/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/batchrevoke"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BatchRevokePermissionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Revokes authorizations in batches.</p>
     * 
     * @param request BatchRevokePermissionsRequest
     * @return BatchRevokePermissionsResponse
     */
    public BatchRevokePermissionsResponse batchRevokePermissions(String catalogId, BatchRevokePermissionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.batchRevokePermissionsWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a data catalog.</p>
     * 
     * @param request CreateCatalogRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateCatalogResponse
     */
    public CreateCatalogResponse createCatalogWithOptions(CreateCatalogRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.isShared)) {
            body.put("isShared", request.isShared);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.options)) {
            body.put("options", request.options);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shareId)) {
            body.put("shareId", request.shareId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            body.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateCatalog"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateCatalogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a data catalog.</p>
     * 
     * @param request CreateCatalogRequest
     * @return CreateCatalogResponse
     */
    public CreateCatalogResponse createCatalog(CreateCatalogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createCatalogWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a database.</p>
     * 
     * @param request CreateDatabaseRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateDatabaseResponse
     */
    public CreateDatabaseResponse createDatabaseWithOptions(String catalogId, CreateDatabaseRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            body.put("name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.options)) {
            body.put("options", request.options);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateDatabase"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateDatabaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a database.</p>
     * 
     * @param request CreateDatabaseRequest
     * @return CreateDatabaseResponse
     */
    public CreateDatabaseResponse createDatabase(String catalogId, CreateDatabaseRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createDatabaseWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a recipient.</p>
     * 
     * @param request CreateReceiverRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateReceiverResponse
     */
    public CreateReceiverResponse createReceiverWithOptions(CreateReceiverRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comment)) {
            body.put("comment", request.comment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.receiverName)) {
            body.put("receiverName", request.receiverName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.receiverTenantId)) {
            body.put("receiverTenantId", request.receiverTenantId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateReceiver"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/receivers"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateReceiverResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a recipient.</p>
     * 
     * @param request CreateReceiverRequest
     * @return CreateReceiverResponse
     */
    public CreateReceiverResponse createReceiver(CreateReceiverRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createReceiverWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a role.</p>
     * 
     * @param request CreateRoleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateRoleResponse
     */
    public CreateRoleResponse createRoleWithOptions(CreateRoleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleName)) {
            body.put("roleName", request.roleName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateRole"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a role.</p>
     * 
     * @param request CreateRoleRequest
     * @return CreateRoleResponse
     */
    public CreateRoleResponse createRole(CreateRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createRoleWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a share.</p>
     * 
     * @param request CreateShareRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateShareResponse
     */
    public CreateShareResponse createShareWithOptions(CreateShareRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.comment)) {
            body.put("comment", request.comment);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.enableWrite)) {
            body.put("enableWrite", request.enableWrite);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shareName)) {
            body.put("shareName", request.shareName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateShare"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateShareResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a share.</p>
     * 
     * @param request CreateShareRequest
     * @return CreateShareResponse
     */
    public CreateShareResponse createShare(CreateShareRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createShareWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a data table in a data lake.</p>
     * 
     * @param request CreateTableRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateTableResponse
     */
    public CreateTableResponse createTableWithOptions(String catalogId, String database, CreateTableRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.identifier)) {
            body.put("identifier", request.identifier);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.schema)) {
            body.put("schema", request.schema);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateTable"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateTableResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a data table in a data lake.</p>
     * 
     * @param request CreateTableRequest
     * @return CreateTableResponse
     */
    public CreateTableResponse createTable(String catalogId, String database, CreateTableRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.createTableWithOptions(catalogId, database, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a role.</p>
     * 
     * @param request DeleteRoleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteRoleResponse
     */
    public DeleteRoleResponse deleteRoleWithOptions(DeleteRoleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.rolePrincipal)) {
            query.put("rolePrincipal", request.rolePrincipal);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteRole"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a role.</p>
     * 
     * @param request DeleteRoleRequest
     * @return DeleteRoleResponse
     */
    public DeleteRoleResponse deleteRole(DeleteRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.deleteRoleWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the regions where DLF is activated.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegionsWithOptions(java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRegions"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/service/regions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the regions where DLF is activated.</p>
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegions() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.describeRegionsWithOptions(headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a data lake data catalog. The deletion fails unless the following conditions are met: all tables and self-managed databases in the catalog are deleted, and at least 24 hours have passed since the databases and tables were deleted.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DropCatalogResponse
     */
    public DropCatalogResponse dropCatalogWithOptions(String catalog, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DropCatalog"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs/" + com.aliyun.openapiutil.Client.getEncodeParam(catalog) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DropCatalogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a data lake data catalog. The deletion fails unless the following conditions are met: all tables and self-managed databases in the catalog are deleted, and at least 24 hours have passed since the databases and tables were deleted.</p>
     * @return DropCatalogResponse
     */
    public DropCatalogResponse dropCatalog(String catalog) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.dropCatalogWithOptions(catalog, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a database in a data lake.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DropDatabaseResponse
     */
    public DropDatabaseResponse dropDatabaseWithOptions(String catalogId, String database, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DropDatabase"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DropDatabaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a database in a data lake.</p>
     * @return DropDatabaseResponse
     */
    public DropDatabaseResponse dropDatabase(String catalogId, String database) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.dropDatabaseWithOptions(catalogId, database, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a recipient.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DropReceiverResponse
     */
    public DropReceiverResponse dropReceiverWithOptions(String receiver, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DropReceiver"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/receivers/" + com.aliyun.openapiutil.Client.getEncodeParam(receiver) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DropReceiverResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a recipient.</p>
     * @return DropReceiverResponse
     */
    public DropReceiverResponse dropReceiver(String receiver) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.dropReceiverWithOptions(receiver, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a share.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DropShareResponse
     */
    public DropShareResponse dropShareWithOptions(String share, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DropShare"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/" + com.aliyun.openapiutil.Client.getEncodeParam(share) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DropShareResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a share.</p>
     * @return DropShareResponse
     */
    public DropShareResponse dropShare(String share) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.dropShareWithOptions(share, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a table in a data lake.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return DropTableResponse
     */
    public DropTableResponse dropTableWithOptions(String catalogId, String database, String table, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DropTable"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + ""),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DropTableResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a table in a data lake.</p>
     * @return DropTableResponse
     */
    public DropTableResponse dropTable(String catalogId, String database, String table) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.dropTableWithOptions(catalogId, database, table, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the tenant access control settings.</p>
     * 
     * @param request GetAccessControlSettingsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetAccessControlSettingsResponse
     */
    public GetAccessControlSettingsResponse getAccessControlSettingsWithOptions(GetAccessControlSettingsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetAccessControlSettings"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/access-control-settings"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetAccessControlSettingsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the tenant access control settings.</p>
     * 
     * @param request GetAccessControlSettingsRequest
     * @return GetAccessControlSettingsResponse
     */
    public GetAccessControlSettingsResponse getAccessControlSettings(GetAccessControlSettingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getAccessControlSettingsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of the data catalog.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCatalogResponse
     */
    public GetCatalogResponse getCatalogWithOptions(String catalog, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCatalog"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs/" + com.aliyun.openapiutil.Client.getEncodeParam(catalog) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCatalogResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of the data catalog.</p>
     * @return GetCatalogResponse
     */
    public GetCatalogResponse getCatalog(String catalog) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCatalogWithOptions(catalog, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a data catalog.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCatalogByIdResponse
     */
    public GetCatalogByIdResponse getCatalogByIdWithOptions(String id, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCatalogById"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs/id/" + com.aliyun.openapiutil.Client.getEncodeParam(id) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCatalogByIdResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a data catalog.</p>
     * @return GetCatalogByIdResponse
     */
    public GetCatalogByIdResponse getCatalogById(String id) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCatalogByIdWithOptions(id, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation returns the DLF data access role and KMS key policy authorization statement required to configure BYOK SSE KMS. The customer master key is configured at the catalog level through oss.sse.kms.key-id. When creating a table, you can enable SSE KMS for the table by setting the table property oss.sse.kms.enabled=true. Tables with KMS encryption enabled and tables without encryption can coexist under the same catalog.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the DLF data access role ARN and KMS key policy authorization statement required to configure BYOK SSE KMS for a catalog. This operation returns the DLF data access role and KMS key policy authorization statement required to configure BYOK SSE KMS. The customer master key is configured at the catalog level through oss.sse.kms.key-id. When creating a table, you can enable SSE KMS for the table by setting the table property oss.sse.kms.enabled=true. Tables with KMS encryption enabled and tables without encryption can coexist under the same catalog.</p>
     * 
     * @param request GetCatalogKmsGrantsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCatalogKmsGrantsResponse
     */
    public GetCatalogKmsGrantsResponse getCatalogKmsGrantsWithOptions(String catalog, GetCatalogKmsGrantsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCatalogKmsGrants"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs/" + com.aliyun.openapiutil.Client.getEncodeParam(catalog) + "/kms/grants"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCatalogKmsGrantsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation returns the DLF data access role and KMS key policy authorization statement required to configure BYOK SSE KMS. The customer master key is configured at the catalog level through oss.sse.kms.key-id. When creating a table, you can enable SSE KMS for the table by setting the table property oss.sse.kms.enabled=true. Tables with KMS encryption enabled and tables without encryption can coexist under the same catalog.</p>
     * 
     * <b>summary</b> : 
     * <p>Retrieves the DLF data access role ARN and KMS key policy authorization statement required to configure BYOK SSE KMS for a catalog. This operation returns the DLF data access role and KMS key policy authorization statement required to configure BYOK SSE KMS. The customer master key is configured at the catalog level through oss.sse.kms.key-id. When creating a table, you can enable SSE KMS for the table by setting the table property oss.sse.kms.enabled=true. Tables with KMS encryption enabled and tables without encryption can coexist under the same catalog.</p>
     * 
     * @param request GetCatalogKmsGrantsRequest
     * @return GetCatalogKmsGrantsResponse
     */
    public GetCatalogKmsGrantsResponse getCatalogKmsGrants(String catalog, GetCatalogKmsGrantsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCatalogKmsGrantsWithOptions(catalog, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage overview of a data catalog.</p>
     * 
     * @param request GetCatalogSummaryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCatalogSummaryResponse
     */
    public GetCatalogSummaryResponse getCatalogSummaryWithOptions(String catalogId, GetCatalogSummaryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCatalogSummary"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/storage-summary"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCatalogSummaryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage overview of a data catalog.</p>
     * 
     * @param request GetCatalogSummaryRequest
     * @return GetCatalogSummaryResponse
     */
    public GetCatalogSummaryResponse getCatalogSummary(String catalogId, GetCatalogSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCatalogSummaryWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage overview trends of a data catalog.</p>
     * 
     * @param request GetCatalogSummaryTrendRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCatalogSummaryTrendResponse
     */
    public GetCatalogSummaryTrendResponse getCatalogSummaryTrendWithOptions(String catalogId, GetCatalogSummaryTrendRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.endDate)) {
            query.put("endDate", request.endDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startDate)) {
            query.put("startDate", request.startDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCatalogSummaryTrend"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/storage-summary/trend"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCatalogSummaryTrendResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the storage overview trends of a data catalog.</p>
     * 
     * @param request GetCatalogSummaryTrendRequest
     * @return GetCatalogSummaryTrendResponse
     */
    public GetCatalogSummaryTrendResponse getCatalogSummaryTrend(String catalogId, GetCatalogSummaryTrendRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCatalogSummaryTrendWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains temporary access credentials for a data lake catalog.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCatalogTokenResponse
     */
    public GetCatalogTokenResponse getCatalogTokenWithOptions(String catalog, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCatalogToken"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs/" + com.aliyun.openapiutil.Client.getEncodeParam(catalog) + "/token"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCatalogTokenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains temporary access credentials for a data lake catalog.</p>
     * @return GetCatalogTokenResponse
     */
    public GetCatalogTokenResponse getCatalogToken(String catalog) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getCatalogTokenWithOptions(catalog, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a specific database in a data lake.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDatabaseResponse
     */
    public GetDatabaseResponse getDatabaseWithOptions(String catalogId, String database, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDatabase"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDatabaseResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a specific database in a data lake.</p>
     * @return GetDatabaseResponse
     */
    public GetDatabaseResponse getDatabase(String catalogId, String database) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDatabaseWithOptions(catalogId, database, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the database storage overview.</p>
     * 
     * @param request GetDatabaseSummaryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetDatabaseSummaryResponse
     */
    public GetDatabaseSummaryResponse getDatabaseSummaryWithOptions(String catalogId, String database, GetDatabaseSummaryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetDatabaseSummary"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/storage-summary"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetDatabaseSummaryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the database storage overview.</p>
     * 
     * @param request GetDatabaseSummaryRequest
     * @return GetDatabaseSummaryResponse
     */
    public GetDatabaseSummaryResponse getDatabaseSummary(String catalogId, String database, GetDatabaseSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getDatabaseSummaryWithOptions(catalogId, database, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the Iceberg database.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetIcebergNamespaceResponse
     */
    public GetIcebergNamespaceResponse getIcebergNamespaceWithOptions(String catalogId, String namespace, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetIcebergNamespace"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/iceberg/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetIcebergNamespaceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the Iceberg database.</p>
     * @return GetIcebergNamespaceResponse
     */
    public GetIcebergNamespaceResponse getIcebergNamespace(String catalogId, String namespace) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getIcebergNamespaceWithOptions(catalogId, namespace, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a table.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetIcebergTableResponse
     */
    public GetIcebergTableResponse getIcebergTableWithOptions(String catalogId, String namespace, String table, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetIcebergTable"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/iceberg/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetIcebergTableResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a table.</p>
     * @return GetIcebergTableResponse
     */
    public GetIcebergTableResponse getIcebergTable(String catalogId, String namespace, String table) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getIcebergTableWithOptions(catalogId, namespace, table, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a query.</p>
     * 
     * @param request GetQueryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetQueryResponse
     */
    public GetQueryResponse getQueryWithOptions(String queryId, GetQueryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetQuery"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/query/" + com.aliyun.openapiutil.Client.getEncodeParam(queryId) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetQueryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a query.</p>
     * 
     * @param request GetQueryRequest
     * @return GetQueryResponse
     */
    public GetQueryResponse getQuery(String queryId, GetQueryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getQueryWithOptions(queryId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a receiver.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetReceiverResponse
     */
    public GetReceiverResponse getReceiverWithOptions(String receiver, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetReceiver"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/receivers/" + com.aliyun.openapiutil.Client.getEncodeParam(receiver) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetReceiverResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a receiver.</p>
     * @return GetReceiverResponse
     */
    public GetReceiverResponse getReceiver(String receiver) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getReceiverWithOptions(receiver, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the DLF activation status of in a region.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRegionStatusResponse
     */
    public GetRegionStatusResponse getRegionStatusWithOptions(java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRegionStatus"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/service/status"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRegionStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the DLF activation status of in a region.</p>
     * @return GetRegionStatusResponse
     */
    public GetRegionStatusResponse getRegionStatus() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRegionStatusWithOptions(headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a role.</p>
     * 
     * @param request GetRoleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRoleResponse
     */
    public GetRoleResponse getRoleWithOptions(GetRoleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.rolePrincipal)) {
            query.put("rolePrincipal", request.rolePrincipal);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRole"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a role.</p>
     * 
     * @param request GetRoleRequest
     * @return GetRoleResponse
     */
    public GetRoleResponse getRole(GetRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getRoleWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a share.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetShareResponse
     */
    public GetShareResponse getShareWithOptions(String share, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetShare"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/" + com.aliyun.openapiutil.Client.getEncodeParam(share) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetShareResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a share.</p>
     * @return GetShareResponse
     */
    public GetShareResponse getShare(String share) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getShareWithOptions(share, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a data table in a data lake.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTableResponse
     */
    public GetTableResponse getTableWithOptions(String catalogId, String database, String table, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTable"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + ""),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTableResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the details of a data table in a data lake.</p>
     * @return GetTableResponse
     */
    public GetTableResponse getTable(String catalogId, String database, String table) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTableWithOptions(catalogId, database, table, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the compaction details of a table.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTableCompactionResponse
     */
    public GetTableCompactionResponse getTableCompactionWithOptions(String catalogId, String database, String table, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTableCompaction"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/compaction"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTableCompactionResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the compaction details of a table.</p>
     * @return GetTableCompactionResponse
     */
    public GetTableCompactionResponse getTableCompaction(String catalogId, String database, String table) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTableCompactionWithOptions(catalogId, database, table, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a table snapshot.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTableSnapshotResponse
     */
    public GetTableSnapshotResponse getTableSnapshotWithOptions(String catalogId, String database, String table, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTableSnapshot"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/snapshot"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTableSnapshotResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a table snapshot.</p>
     * @return GetTableSnapshotResponse
     */
    public GetTableSnapshotResponse getTableSnapshot(String catalogId, String database, String table) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTableSnapshotWithOptions(catalogId, database, table, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the table storage overview.</p>
     * 
     * @param request GetTableSummaryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTableSummaryResponse
     */
    public GetTableSummaryResponse getTableSummaryWithOptions(String catalogId, String database, String table, GetTableSummaryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.date)) {
            query.put("date", request.date);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTableSummary"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/storage-summary"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTableSummaryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the table storage overview.</p>
     * 
     * @param request GetTableSummaryRequest
     * @return GetTableSummaryResponse
     */
    public GetTableSummaryResponse getTableSummary(String catalogId, String database, String table, GetTableSummaryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTableSummaryWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains temporary access credentials for a data lake table.</p>
     * 
     * @param request GetTableTokenRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetTableTokenResponse
     */
    public GetTableTokenResponse getTableTokenWithOptions(String catalogId, String database, String table, GetTableTokenRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.isInternal)) {
            query.put("isInternal", request.isInternal);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetTableToken"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/token"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetTableTokenResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Obtains temporary access credentials for a data lake table.</p>
     * 
     * @param request GetTableTokenRequest
     * @return GetTableTokenResponse
     */
    public GetTableTokenResponse getTableToken(String catalogId, String database, String table, GetTableTokenRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getTableTokenWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a user.</p>
     * 
     * @param request GetUserRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetUserResponse
     */
    public GetUserResponse getUserWithOptions(GetUserRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.userPrincipal)) {
            query.put("userPrincipal", request.userPrincipal);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetUser"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/users"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetUserResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a user.</p>
     * 
     * @param request GetUserRequest
     * @return GetUserResponse
     */
    public GetUserResponse getUser(GetUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getUserWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the VPC configuration.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetVpcConfigResponse
     */
    public GetVpcConfigResponse getVpcConfigWithOptions(java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetVpcConfig"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/vpc"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetVpcConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the VPC configuration.</p>
     * @return GetVpcConfigResponse
     */
    public GetVpcConfigResponse getVpcConfig() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.getVpcConfigWithOptions(headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Grants role permissions to users in batches.</p>
     * 
     * @param request GrantRoleToUsersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return GrantRoleToUsersResponse
     */
    public GrantRoleToUsersResponse grantRoleToUsersWithOptions(GrantRoleToUsersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.rolePrincipal)) {
            body.put("rolePrincipal", request.rolePrincipal);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userPrincipals)) {
            body.put("userPrincipals", request.userPrincipals);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GrantRoleToUsers"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles/grant"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GrantRoleToUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Grants role permissions to users in batches.</p>
     * 
     * @param request GrantRoleToUsersRequest
     * @return GrantRoleToUsersResponse
     */
    public GrantRoleToUsersResponse grantRoleToUsers(GrantRoleToUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.grantRoleToUsersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists data catalogs.</p>
     * 
     * @param request ListCatalogsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListCatalogsResponse
     */
    public ListCatalogsResponse listCatalogsWithOptions(ListCatalogsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogNamePattern)) {
            query.put("catalogNamePattern", request.catalogNamePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListCatalogs"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListCatalogsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists data catalogs.</p>
     * 
     * @param request ListCatalogsRequest
     * @return ListCatalogsResponse
     */
    public ListCatalogsResponse listCatalogs(ListCatalogsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listCatalogsWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation returns the Data Lake Formation (DLF) data access role and Key Management Service (KMS) key policy authorization statements required to configure Bring Your Own Key (BYOK) server-side encryption (SSE) with KMS. The customer master key is configured at the catalog level by using the oss.sse.kms.key-id property. When you create a table, you can enable SSE-KMS for the table by setting the table property oss.sse.kms.enabled to true. Tables with KMS encryption enabled and tables without encryption can coexist in the same catalog.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve the list of databases in the data lake by using paging.</p>
     * 
     * @param request ListDatabaseDetailsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDatabaseDetailsResponse
     */
    public ListDatabaseDetailsResponse listDatabaseDetailsWithOptions(String catalogId, ListDatabaseDetailsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.databaseNamePattern)) {
            query.put("databaseNamePattern", request.databaseNamePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDatabaseDetails"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/database-details"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDatabaseDetailsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation returns the Data Lake Formation (DLF) data access role and Key Management Service (KMS) key policy authorization statements required to configure Bring Your Own Key (BYOK) server-side encryption (SSE) with KMS. The customer master key is configured at the catalog level by using the oss.sse.kms.key-id property. When you create a table, you can enable SSE-KMS for the table by setting the table property oss.sse.kms.enabled to true. Tables with KMS encryption enabled and tables without encryption can coexist in the same catalog.</p>
     * 
     * <b>summary</b> : 
     * <p>Performs a paged query to retrieve the list of databases in the data lake by using paging.</p>
     * 
     * @param request ListDatabaseDetailsRequest
     * @return ListDatabaseDetailsResponse
     */
    public ListDatabaseDetailsResponse listDatabaseDetails(String catalogId, ListDatabaseDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDatabaseDetailsWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists databases.</p>
     * 
     * @param request ListDatabasesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListDatabasesResponse
     */
    public ListDatabasesResponse listDatabasesWithOptions(String catalogId, ListDatabasesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.databaseNamePattern)) {
            query.put("databaseNamePattern", request.databaseNamePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListDatabases"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListDatabasesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists databases.</p>
     * 
     * @param request ListDatabasesRequest
     * @return ListDatabasesResponse
     */
    public ListDatabasesResponse listDatabases(String catalogId, ListDatabasesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listDatabasesWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists functions.</p>
     * 
     * @param request ListFunctionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListFunctionsResponse
     */
    public ListFunctionsResponse listFunctionsWithOptions(String catalogId, String database, ListFunctionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.functionNamePattern)) {
            query.put("functionNamePattern", request.functionNamePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListFunctions"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/functions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListFunctionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists functions.</p>
     * 
     * @param request ListFunctionsRequest
     * @return ListFunctionsResponse
     */
    public ListFunctionsResponse listFunctions(String catalogId, String database, ListFunctionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listFunctionsWithOptions(catalogId, database, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of Iceberg databases.</p>
     * 
     * @param request ListIcebergNamespaceDetailsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIcebergNamespaceDetailsResponse
     */
    public ListIcebergNamespaceDetailsResponse listIcebergNamespaceDetailsWithOptions(String catalogId, ListIcebergNamespaceDetailsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.namespaceNamePattern)) {
            query.put("namespaceNamePattern", request.namespaceNamePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIcebergNamespaceDetails"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/iceberg/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/namespace-details"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIcebergNamespaceDetailsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of Iceberg databases.</p>
     * 
     * @param request ListIcebergNamespaceDetailsRequest
     * @return ListIcebergNamespaceDetailsResponse
     */
    public ListIcebergNamespaceDetailsResponse listIcebergNamespaceDetails(String catalogId, ListIcebergNamespaceDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIcebergNamespaceDetailsWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the snapshots of an Iceberg table.</p>
     * 
     * @param request ListIcebergSnapshotsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIcebergSnapshotsResponse
     */
    public ListIcebergSnapshotsResponse listIcebergSnapshotsWithOptions(String catalogId, String namespace, String table, ListIcebergSnapshotsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIcebergSnapshots"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/iceberg/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/snapshots"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIcebergSnapshotsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the snapshots of an Iceberg table.</p>
     * 
     * @param request ListIcebergSnapshotsRequest
     * @return ListIcebergSnapshotsResponse
     */
    public ListIcebergSnapshotsResponse listIcebergSnapshots(String catalogId, String namespace, String table, ListIcebergSnapshotsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIcebergSnapshotsWithOptions(catalogId, namespace, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of Iceberg tables.</p>
     * 
     * @param request ListIcebergTableDetailsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListIcebergTableDetailsResponse
     */
    public ListIcebergTableDetailsResponse listIcebergTableDetailsWithOptions(String catalogId, String namespace, ListIcebergTableDetailsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableNamePattern)) {
            query.put("tableNamePattern", request.tableNamePattern);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListIcebergTableDetails"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/iceberg/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/namespaces/" + com.aliyun.openapiutil.Client.getEncodeParam(namespace) + "/table-details"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListIcebergTableDetailsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of Iceberg tables.</p>
     * 
     * @param request ListIcebergTableDetailsRequest
     * @return ListIcebergTableDetailsResponse
     */
    public ListIcebergTableDetailsResponse listIcebergTableDetails(String catalogId, String namespace, ListIcebergTableDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listIcebergTableDetailsWithOptions(catalogId, namespace, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the partition storage overview list.</p>
     * 
     * @param request ListPartitionSummariesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPartitionSummariesResponse
     */
    public ListPartitionSummariesResponse listPartitionSummariesWithOptions(String catalogId, String database, String table, ListPartitionSummariesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionNamePattern)) {
            query.put("partitionNamePattern", request.partitionNamePattern);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPartitionSummaries"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/partitions/storage-summary"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPartitionSummariesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the partition storage overview list.</p>
     * 
     * @param request ListPartitionSummariesRequest
     * @return ListPartitionSummariesResponse
     */
    public ListPartitionSummariesResponse listPartitionSummaries(String catalogId, String database, String table, ListPartitionSummariesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPartitionSummariesWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of partitions for a data table.</p>
     * 
     * @param request ListPartitionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPartitionsResponse
     */
    public ListPartitionsResponse listPartitionsWithOptions(String catalogId, String database, String table, ListPartitionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partitionNamePattern)) {
            query.put("partitionNamePattern", request.partitionNamePattern);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPartitions"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/partitions"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPartitionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of partitions for a data table.</p>
     * 
     * @param request ListPartitionsRequest
     * @return ListPartitionsResponse
     */
    public ListPartitionsResponse listPartitions(String catalogId, String database, String table, ListPartitionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPartitionsWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of partitions by name.</p>
     * 
     * @param request ListPartitionsByNamesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPartitionsByNamesResponse
     */
    public ListPartitionsByNamesResponse listPartitionsByNamesWithOptions(String catalogId, String database, String table, ListPartitionsByNamesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.specs)) {
            body.put("specs", request.specs);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPartitionsByNames"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/partitions/list-by-names"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPartitionsByNamesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of partitions by name.</p>
     * 
     * @param request ListPartitionsByNamesRequest
     * @return ListPartitionsByNamesResponse
     */
    public ListPartitionsByNamesResponse listPartitionsByNames(String catalogId, String database, String table, ListPartitionsByNamesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPartitionsByNamesWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the permissions for a specified resource or principal.</p>
     * 
     * @param request ListPermissionsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListPermissionsResponse
     */
    public ListPermissionsResponse listPermissionsWithOptions(String catalogId, ListPermissionsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.database)) {
            query.put("database", request.database);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.function)) {
            query.put("function", request.function);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.principal)) {
            query.put("principal", request.principal);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.table)) {
            query.put("table", request.table);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.view)) {
            query.put("view", request.view);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListPermissions"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/permissions/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListPermissionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the permissions for a specified resource or principal.</p>
     * 
     * @param request ListPermissionsRequest
     * @return ListPermissionsResponse
     */
    public ListPermissionsResponse listPermissions(String catalogId, ListPermissionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listPermissionsWithOptions(catalogId, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of provided shares.</p>
     * 
     * @param request ListProvidedSharesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListProvidedSharesResponse
     */
    public ListProvidedSharesResponse listProvidedSharesWithOptions(ListProvidedSharesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListProvidedShares"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/list/provided"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListProvidedSharesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of provided shares.</p>
     * 
     * @param request ListProvidedSharesRequest
     * @return ListProvidedSharesResponse
     */
    public ListProvidedSharesResponse listProvidedShares(ListProvidedSharesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listProvidedSharesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of accepted shares.</p>
     * 
     * @param request ListReceivedSharesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListReceivedSharesResponse
     */
    public ListReceivedSharesResponse listReceivedSharesWithOptions(ListReceivedSharesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListReceivedShares"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/list/received"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListReceivedSharesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of accepted shares.</p>
     * 
     * @param request ListReceivedSharesRequest
     * @return ListReceivedSharesResponse
     */
    public ListReceivedSharesResponse listReceivedShares(ListReceivedSharesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listReceivedSharesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of recipients.</p>
     * 
     * @param request ListReceiversRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListReceiversResponse
     */
    public ListReceiversResponse listReceiversWithOptions(ListReceiversRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.receiverName)) {
            query.put("receiverName", request.receiverName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListReceivers"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/receivers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListReceiversResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of recipients.</p>
     * 
     * @param request ListReceiversRequest
     * @return ListReceiversResponse
     */
    public ListReceiversResponse listReceivers(ListReceiversRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listReceiversWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of users for a role.</p>
     * 
     * @param request ListRoleUsersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListRoleUsersResponse
     */
    public ListRoleUsersResponse listRoleUsersWithOptions(ListRoleUsersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rolePrincipal)) {
            query.put("rolePrincipal", request.rolePrincipal);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListRoleUsers"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles/users/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListRoleUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of users for a role.</p>
     * 
     * @param request ListRoleUsersRequest
     * @return ListRoleUsersResponse
     */
    public ListRoleUsersResponse listRoleUsers(ListRoleUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listRoleUsersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of roles.</p>
     * 
     * @param request ListRolesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListRolesResponse
     */
    public ListRolesResponse listRolesWithOptions(ListRolesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.roleName)) {
            query.put("roleName", request.roleName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListRoles"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListRolesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of roles.</p>
     * 
     * @param request ListRolesRequest
     * @return ListRolesResponse
     */
    public ListRolesResponse listRoles(ListRolesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listRolesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of receivers in a share.</p>
     * 
     * @param request ListShareReceiversRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListShareReceiversResponse
     */
    public ListShareReceiversResponse listShareReceiversWithOptions(String share, ListShareReceiversRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListShareReceivers"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/" + com.aliyun.openapiutil.Client.getEncodeParam(share) + "/receivers"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListShareReceiversResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of receivers in a share.</p>
     * 
     * @param request ListShareReceiversRequest
     * @return ListShareReceiversResponse
     */
    public ListShareReceiversResponse listShareReceivers(String share, ListShareReceiversRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listShareReceiversWithOptions(share, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of shared resources.</p>
     * 
     * @param request ListShareResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListShareResourcesResponse
     */
    public ListShareResourcesResponse listShareResourcesWithOptions(String share, ListShareResourcesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListShareResources"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/share/shares/" + com.aliyun.openapiutil.Client.getEncodeParam(share) + "/resources"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListShareResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of shared resources.</p>
     * 
     * @param request ListShareResourcesRequest
     * @return ListShareResourcesResponse
     */
    public ListShareResourcesResponse listShareResources(String share, ListShareResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listShareResourcesWithOptions(share, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the snapshots of a table.</p>
     * 
     * @param request ListSnapshotsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListSnapshotsResponse
     */
    public ListSnapshotsResponse listSnapshotsWithOptions(String catalogId, String database, String table, ListSnapshotsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListSnapshots"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/snapshots"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListSnapshotsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the snapshots of a table.</p>
     * 
     * @param request ListSnapshotsRequest
     * @return ListSnapshotsResponse
     */
    public ListSnapshotsResponse listSnapshots(String catalogId, String database, String table, ListSnapshotsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listSnapshotsWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of table details.</p>
     * 
     * @param request ListTableDetailsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTableDetailsResponse
     */
    public ListTableDetailsResponse listTableDetailsWithOptions(String catalogId, String database, ListTableDetailsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableNamePattern)) {
            query.put("tableNamePattern", request.tableNamePattern);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTableDetails"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/table-details"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTableDetailsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of table details.</p>
     * 
     * @param request ListTableDetailsRequest
     * @return ListTableDetailsResponse
     */
    public ListTableDetailsResponse listTableDetails(String catalogId, String database, ListTableDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTableDetailsWithOptions(catalogId, database, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of tables in the data lake.</p>
     * 
     * @param request ListTablesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTablesResponse
     */
    public ListTablesResponse listTablesWithOptions(String catalogId, String database, ListTablesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tableNamePattern)) {
            query.put("tableNamePattern", request.tableNamePattern);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTables"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTablesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of tables in the data lake.</p>
     * 
     * @param request ListTablesRequest
     * @return ListTablesResponse
     */
    public ListTablesResponse listTables(String catalogId, String database, ListTablesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listTablesWithOptions(catalogId, database, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of user roles.</p>
     * 
     * @param request ListUserRolesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUserRolesResponse
     */
    public ListUserRolesResponse listUserRolesWithOptions(ListUserRolesRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userPrincipal)) {
            query.put("userPrincipal", request.userPrincipal);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUserRoles"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/users/roles/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListUserRolesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of user roles.</p>
     * 
     * @param request ListUserRolesRequest
     * @return ListUserRolesResponse
     */
    public ListUserRolesResponse listUserRoles(ListUserRolesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listUserRolesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of users.</p>
     * 
     * @param request ListUsersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListUsersResponse
     */
    public ListUsersResponse listUsersWithOptions(ListUsersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userName)) {
            query.put("userName", request.userName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListUsers"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/users/list"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of users.</p>
     * 
     * @param request ListUsersRequest
     * @return ListUsersResponse
     */
    public ListUsersResponse listUsers(ListUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listUsersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of view details.</p>
     * 
     * @param request ListViewDetailsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListViewDetailsResponse
     */
    public ListViewDetailsResponse listViewDetailsWithOptions(String catalogId, String database, ListViewDetailsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.viewNamePattern)) {
            query.put("viewNamePattern", request.viewNamePattern);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListViewDetails"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/view-details"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListViewDetailsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves a list of view details.</p>
     * 
     * @param request ListViewDetailsRequest
     * @return ListViewDetailsResponse
     */
    public ListViewDetailsResponse listViewDetails(String catalogId, String database, ListViewDetailsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listViewDetailsWithOptions(catalogId, database, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of view names.</p>
     * 
     * @param request ListViewsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListViewsResponse
     */
    public ListViewsResponse listViewsWithOptions(String catalogId, String database, ListViewsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("maxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageToken)) {
            query.put("pageToken", request.pageToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.viewNamePattern)) {
            query.put("viewNamePattern", request.viewNamePattern);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListViews"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/views"),
            new TeaPair("method", "GET"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListViewsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the list of view names.</p>
     * 
     * @param request ListViewsRequest
     * @return ListViewsResponse
     */
    public ListViewsResponse listViews(String catalogId, String database, ListViewsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.listViewsWithOptions(catalogId, database, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>主动触发对指定登记分区底层数据文件实际存储状态的核验。
     * 常用于在分区刚转为归档（ARCHIVE）或冷归档（COLD_ARCHIVE）未满 2 天时提前确认归档完成以解除解冻等待限制，或在解冻等待（TO_RESTORE_WAITING）期间主动同步最新状态。
     * 核验为异步执行，请求受理成功后返回 HTTP 200（响应体为空 JSON 对象），可通过 ListPartitionsByNames 或 ListPartitions 查询分区的 storageRefreshStatus（PENDING 表示核验中、CONFIRMED 表示已确认一致、UNCONFIRMED 表示底层仍在沉降或解冻中、FAILED 表示核验失败）及最新存储状态。</p>
     * 
     * <b>summary</b> : 
     * <p>刷新单个分区的存储状态</p>
     * 
     * @param request RefreshPartitionStorageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RefreshPartitionStorageResponse
     */
    public RefreshPartitionStorageResponse refreshPartitionStorageWithOptions(String catalogId, String database, String table, RefreshPartitionStorageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.partitionName)) {
            body.put("partitionName", request.partitionName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RefreshPartitionStorage"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/partitions/refresh-storage"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RefreshPartitionStorageResponse());
    }

    /**
     * <b>description</b> :
     * <p>主动触发对指定登记分区底层数据文件实际存储状态的核验。
     * 常用于在分区刚转为归档（ARCHIVE）或冷归档（COLD_ARCHIVE）未满 2 天时提前确认归档完成以解除解冻等待限制，或在解冻等待（TO_RESTORE_WAITING）期间主动同步最新状态。
     * 核验为异步执行，请求受理成功后返回 HTTP 200（响应体为空 JSON 对象），可通过 ListPartitionsByNames 或 ListPartitions 查询分区的 storageRefreshStatus（PENDING 表示核验中、CONFIRMED 表示已确认一致、UNCONFIRMED 表示底层仍在沉降或解冻中、FAILED 表示核验失败）及最新存储状态。</p>
     * 
     * <b>summary</b> : 
     * <p>刷新单个分区的存储状态</p>
     * 
     * @param request RefreshPartitionStorageRequest
     * @return RefreshPartitionStorageResponse
     */
    public RefreshPartitionStorageResponse refreshPartitionStorage(String catalogId, String database, String table, RefreshPartitionStorageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.refreshPartitionStorageWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Proactively triggers the verification of the actual storage status of the underlying data files for non-partitioned internal tables whose storage types are managed at the table level. This operation is commonly used to confirm the completion of archiving in advance to initiate a restore operation when a table has been converted to ARCHIVE or COLD_ARCHIVE for less than two days, or to proactively synchronize the latest status during the TO_RESTORE_WAITING period. The verification is executed asynchronously. After the request is successfully accepted, an HTTP 200 status code is returned with an empty JSON object in the response body. You can call the GetTable operation to query the storageRefreshStatus of the table (PENDING indicates that the verification is in progress, CONFIRMED indicates that consistency is confirmed, UNCONFIRMED indicates that the underlying data is still transitioning or being restored, and FAILED indicates that the verification failed) and the latest storage status.</p>
     * 
     * <b>summary</b> : 
     * <p>Refreshes the storage status of a specified non-partitioned table.</p>
     * 
     * @param request RefreshTableStorageRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RefreshTableStorageResponse
     */
    public RefreshTableStorageResponse refreshTableStorageWithOptions(String catalogId, String database, String table, RefreshTableStorageRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RefreshTableStorage"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/refresh-storage"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RefreshTableStorageResponse());
    }

    /**
     * <b>description</b> :
     * <p>Proactively triggers the verification of the actual storage status of the underlying data files for non-partitioned internal tables whose storage types are managed at the table level. This operation is commonly used to confirm the completion of archiving in advance to initiate a restore operation when a table has been converted to ARCHIVE or COLD_ARCHIVE for less than two days, or to proactively synchronize the latest status during the TO_RESTORE_WAITING period. The verification is executed asynchronously. After the request is successfully accepted, an HTTP 200 status code is returned with an empty JSON object in the response body. You can call the GetTable operation to query the storageRefreshStatus of the table (PENDING indicates that the verification is in progress, CONFIRMED indicates that consistency is confirmed, UNCONFIRMED indicates that the underlying data is still transitioning or being restored, and FAILED indicates that the verification failed) and the latest storage status.</p>
     * 
     * <b>summary</b> : 
     * <p>Refreshes the storage status of a specified non-partitioned table.</p>
     * 
     * @param request RefreshTableStorageRequest
     * @return RefreshTableStorageResponse
     */
    public RefreshTableStorageResponse refreshTableStorage(String catalogId, String database, String table, RefreshTableStorageRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.refreshTableStorageWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Syncs users.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RefreshUserSyncResponse
     */
    public RefreshUserSyncResponse refreshUserSyncWithOptions(java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RefreshUserSync"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/usersync"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RefreshUserSyncResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Syncs users.</p>
     * @return RefreshUserSyncResponse
     */
    public RefreshUserSyncResponse refreshUserSync() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.refreshUserSyncWithOptions(headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Removes multiple users from a role.</p>
     * 
     * @param request RevokeRoleFromUsersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RevokeRoleFromUsersResponse
     */
    public RevokeRoleFromUsersResponse revokeRoleFromUsersWithOptions(RevokeRoleFromUsersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.rolePrincipal)) {
            body.put("rolePrincipal", request.rolePrincipal);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userPrincipals)) {
            body.put("userPrincipals", request.userPrincipals);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RevokeRoleFromUsers"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles/revoke"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RevokeRoleFromUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Removes multiple users from a role.</p>
     * 
     * @param request RevokeRoleFromUsersRequest
     * @return RevokeRoleFromUsersResponse
     */
    public RevokeRoleFromUsersResponse revokeRoleFromUsers(RevokeRoleFromUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.revokeRoleFromUsersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Rolls back a table.</p>
     * 
     * @param request RollbackTableRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return RollbackTableResponse
     */
    public RollbackTableResponse rollbackTableWithOptions(String catalogId, String database, String table, RollbackTableRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.instant)) {
            body.put("instant", request.instant);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RollbackTable"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/" + com.aliyun.openapiutil.Client.getEncodeParam(catalogId) + "/databases/" + com.aliyun.openapiutil.Client.getEncodeParam(database) + "/tables/" + com.aliyun.openapiutil.Client.getEncodeParam(table) + "/rollback"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RollbackTableResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Rolls back a table.</p>
     * 
     * @param request RollbackTableRequest
     * @return RollbackTableResponse
     */
    public RollbackTableResponse rollbackTable(String catalogId, String database, String table, RollbackTableRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.rollbackTableWithOptions(catalogId, database, table, request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a query.</p>
     * 
     * @param request SubmitQueryRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubmitQueryResponse
     */
    public SubmitQueryResponse submitQueryWithOptions(SubmitQueryRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.defaultCatalog)) {
            body.put("defaultCatalog", request.defaultCatalog);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.defaultDatabase)) {
            body.put("defaultDatabase", request.defaultDatabase);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.limit)) {
            body.put("limit", request.limit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sql)) {
            body.put("sql", request.sql);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tier)) {
            body.put("tier", request.tier);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SubmitQuery"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/query"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubmitQueryResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits a query.</p>
     * 
     * @param request SubmitQueryRequest
     * @return SubmitQueryResponse
     */
    public SubmitQueryResponse submitQuery(SubmitQueryRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.submitQueryWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Subscribes to DLF in the current region.</p>
     * 
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return SubscribeResponse
     */
    public SubscribeResponse subscribeWithOptions(java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers)
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "Subscribe"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/service/subscribe"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SubscribeResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Subscribes to DLF in the current region.</p>
     * @return SubscribeResponse
     */
    public SubscribeResponse subscribe() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.subscribeWithOptions(headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes tags from resources.</p>
     * 
     * @param tmpReq UntagResourcesRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResourcesWithOptions(UntagResourcesRequest tmpReq, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        UntagResourcesShrinkRequest request = new UntagResourcesShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.resourceId)) {
            request.resourceIdShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.resourceId, "resourceId", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.tagKey)) {
            request.tagKeyShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.tagKey, "tagKey", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.all)) {
            query.put("all", request.all);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceIdShrink)) {
            query.put("resourceId", request.resourceIdShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("resourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagKeyShrink)) {
            query.put("tagKey", request.tagKeyShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UntagResources"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/tags"),
            new TeaPair("method", "DELETE"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UntagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes tags from resources.</p>
     * 
     * @param request UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResources(UntagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.untagResourcesWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the tenant access control settings.</p>
     * 
     * @param request UpdateAccessControlSettingsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateAccessControlSettingsResponse
     */
    public UpdateAccessControlSettingsResponse updateAccessControlSettingsWithOptions(UpdateAccessControlSettingsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.catalogVisibilityEnabled)) {
            body.put("catalogVisibilityEnabled", request.catalogVisibilityEnabled);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateAccessControlSettings"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/access-control-settings"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateAccessControlSettingsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the tenant access control settings.</p>
     * 
     * @param request UpdateAccessControlSettingsRequest
     * @return UpdateAccessControlSettingsResponse
     */
    public UpdateAccessControlSettingsResponse updateAccessControlSettings(UpdateAccessControlSettingsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateAccessControlSettingsWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a role.</p>
     * 
     * @param request UpdateRoleRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateRoleResponse
     */
    public UpdateRoleResponse updateRoleWithOptions(UpdateRoleRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            body.put("description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.displayName)) {
            body.put("displayName", request.displayName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rolePrincipal)) {
            body.put("rolePrincipal", request.rolePrincipal);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateRole"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateRoleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a role.</p>
     * 
     * @param request UpdateRoleRequest
     * @return UpdateRoleResponse
     */
    public UpdateRoleResponse updateRole(UpdateRoleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateRoleWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates role users.</p>
     * 
     * @param request UpdateRoleUsersRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateRoleUsersResponse
     */
    public UpdateRoleUsersResponse updateRoleUsersWithOptions(UpdateRoleUsersRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.rolePrincipal)) {
            body.put("rolePrincipal", request.rolePrincipal);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.userPrincipals)) {
            body.put("userPrincipals", request.userPrincipals);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateRoleUsers"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/roles/users"),
            new TeaPair("method", "PUT"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateRoleUsersResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates role users.</p>
     * 
     * @param request UpdateRoleUsersRequest
     * @return UpdateRoleUsersResponse
     */
    public UpdateRoleUsersResponse updateRoleUsers(UpdateRoleUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateRoleUsersWithOptions(request, headers, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the trusted VPC configuration.</p>
     * 
     * @param request UpdateVpcConfigRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateVpcConfigResponse
     */
    public UpdateVpcConfigResponse updateVpcConfigWithOptions(UpdateVpcConfigRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.removals)) {
            body.put("removals", request.removals);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.updates)) {
            body.put("updates", request.updates);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateVpcConfig"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/auth/vpc"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "none")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateVpcConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates the trusted VPC configuration.</p>
     * 
     * @param request UpdateVpcConfigRequest
     * @return UpdateVpcConfigResponse
     */
    public UpdateVpcConfigResponse updateVpcConfig(UpdateVpcConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.updateVpcConfigWithOptions(request, headers, runtime);
    }

    /**
     * <b>description</b> :
     * <p>This operation only validates whether the specified customer master key (CMK) can be used for BYOK SSE-KMS of the Catalog. It does not automatically enable encryption for all tables in the Catalog. The CMK is configured at the Catalog level through oss.sse.kms.key-id. When creating a table, set the table property oss.sse.kms.enabled=true to enable SSE-KMS for the specified table.</p>
     * 
     * <b>summary</b> : 
     * <p>Validates the BYOK SSE-KMS configuration of a Catalog: performs an SSE-KMS write probe on the storage bucket using the issued temporary credentials. This operation only validates whether the specified customer master key (CMK) can be used for BYOK SSE-KMS of the Catalog. It does not automatically enable encryption for all tables in the Catalog. The CMK is configured at the Catalog level through oss.sse.kms.key-id. When creating a table, set the table property oss.sse.kms.enabled=true to enable SSE-KMS for the specified table.</p>
     * 
     * @param request VerifyCatalogKmsRequest
     * @param headers map
     * @param runtime runtime options for this request RuntimeOptions
     * @return VerifyCatalogKmsResponse
     */
    public VerifyCatalogKmsResponse verifyCatalogKmsWithOptions(String catalog, VerifyCatalogKmsRequest request, java.util.Map<String, String> headers, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.kmsKeyId)) {
            body.put("kmsKeyId", request.kmsKeyId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("headers", headers),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VerifyCatalogKms"),
            new TeaPair("version", "2025-03-10"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/dlf/v1/catalogs/" + com.aliyun.openapiutil.Client.getEncodeParam(catalog) + "/kms/verify"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "ROA"),
            new TeaPair("reqBodyType", "json"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VerifyCatalogKmsResponse());
    }

    /**
     * <b>description</b> :
     * <p>This operation only validates whether the specified customer master key (CMK) can be used for BYOK SSE-KMS of the Catalog. It does not automatically enable encryption for all tables in the Catalog. The CMK is configured at the Catalog level through oss.sse.kms.key-id. When creating a table, set the table property oss.sse.kms.enabled=true to enable SSE-KMS for the specified table.</p>
     * 
     * <b>summary</b> : 
     * <p>Validates the BYOK SSE-KMS configuration of a Catalog: performs an SSE-KMS write probe on the storage bucket using the issued temporary credentials. This operation only validates whether the specified customer master key (CMK) can be used for BYOK SSE-KMS of the Catalog. It does not automatically enable encryption for all tables in the Catalog. The CMK is configured at the Catalog level through oss.sse.kms.key-id. When creating a table, set the table property oss.sse.kms.enabled=true to enable SSE-KMS for the specified table.</p>
     * 
     * @param request VerifyCatalogKmsRequest
     * @return VerifyCatalogKmsResponse
     */
    public VerifyCatalogKmsResponse verifyCatalogKms(String catalog, VerifyCatalogKmsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        java.util.Map<String, String> headers = new java.util.HashMap<>();
        return this.verifyCatalogKmsWithOptions(catalog, request, headers, runtime);
    }
}
