// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511;

import com.aliyun.tea.*;
import com.aliyun.sgw20180511.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "sgw";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("cn-qingdao", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-beijing", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-chengdu", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-hongkong", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("us-east-1", "sgw.us-west-1.aliyuncs.com"),
            new TeaPair("cn-guangzhou", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-heyuan", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-wulanchabu", "sgw.cn-shanghai.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "sgw.cn-shanghai-finance-1.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("sgw", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>Make sure that you have created an express synchronization group. If not, you can call CreateExpressSync to create an express synchronization group. The bucket of the synchronization group must be the same as the bucket of the share.</li>
     * <li>If the share name you specify is empty, the request is ignored.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds one or more shares to an express synchronization group.</p>
     * 
     * @param request AddSharesToExpressSyncRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return AddSharesToExpressSyncResponse
     */
    public AddSharesToExpressSyncResponse addSharesToExpressSyncWithOptions(AddSharesToExpressSyncRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expressSyncId)) {
            query.put("ExpressSyncId", request.expressSyncId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayShares)) {
            query.put("GatewayShares", request.gatewayShares);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "AddSharesToExpressSync"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new AddSharesToExpressSyncResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>Make sure that you have created an express synchronization group. If not, you can call CreateExpressSync to create an express synchronization group. The bucket of the synchronization group must be the same as the bucket of the share.</li>
     * <li>If the share name you specify is empty, the request is ignored.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds one or more shares to an express synchronization group.</p>
     * 
     * @param request AddSharesToExpressSyncRequest
     * @return AddSharesToExpressSyncResponse
     */
    public AddSharesToExpressSyncResponse addSharesToExpressSync(AddSharesToExpressSyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.addSharesToExpressSyncWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you invoke this operation, take note of the following items:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/mns/product-overview/pricing-1">pricing</a> of Simple Message Queue (formerly MNS) before you invoke this operation. The fees for Simple Message Queue (formerly MNS) consist of topic and queue fees, and are billed on a daily basis. Each express synchronization group is billed as one topic, and each share added to the synchronization group is billed as one queue.&lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Simple Message Queue (formerly MNS) before you invoke this operation. The fees for Simple Message Queue (formerly MNS) consist of topic and queue fees, and are billed on a daily basis. Each express synchronization group is billed as one topic, and each share added to the synchronization group is billed as one queue.</p>
     * <ul>
     * <li>The express synchronization feature relies on Simple Message Queue (formerly MNS). Therefore, using express synchronization incurs fees for the corresponding service.</li>
     * <li>By using the express synchronization feature, you can add one or more shares connected to the same OSS bucket to a synchronization group. Any changes made to the data in the bucket are synchronized to the local clients of all shares in the synchronization group. This eliminates the need to perform reverse synchronization for each share individually, improving the efficiency and accuracy of data synchronization.</li>
     * <li>Currently, only standard, enhanced, and compute-optimized instance cloud storage gateways support the express synchronization feature.</li>
     * <li>Confirm that you have created a file gateway and added a cache. If not, create a file gateway and add a cache.</li>
     * <li>Confirm that you have created an OSS bucket and configured an NFS or SMB share between the file gateway and the OSS bucket.</li>
     * <li>You can invoke the DescribeSharesBucketInfoForExpressSync operation to query the information about buckets that can be added to an express synchronization group.</li>
     * <li>Confirm that you have activated Simple Message Queue (formerly MNS) and completed the authorization.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an express synchronization group.</p>
     * 
     * @param request CreateExpressSyncRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateExpressSyncResponse
     */
    public CreateExpressSyncResponse createExpressSyncWithOptions(CreateExpressSyncRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketPrefix)) {
            query.put("BucketPrefix", request.bucketPrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketRegion)) {
            query.put("BucketRegion", request.bucketRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateExpressSync"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateExpressSyncResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you invoke this operation, take note of the following items:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.alibabacloud.com/help/en/mns/product-overview/pricing-1">pricing</a> of Simple Message Queue (formerly MNS) before you invoke this operation. The fees for Simple Message Queue (formerly MNS) consist of topic and queue fees, and are billed on a daily basis. Each express synchronization group is billed as one topic, and each share added to the synchronization group is billed as one queue.&lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Simple Message Queue (formerly MNS) before you invoke this operation. The fees for Simple Message Queue (formerly MNS) consist of topic and queue fees, and are billed on a daily basis. Each express synchronization group is billed as one topic, and each share added to the synchronization group is billed as one queue.</p>
     * <ul>
     * <li>The express synchronization feature relies on Simple Message Queue (formerly MNS). Therefore, using express synchronization incurs fees for the corresponding service.</li>
     * <li>By using the express synchronization feature, you can add one or more shares connected to the same OSS bucket to a synchronization group. Any changes made to the data in the bucket are synchronized to the local clients of all shares in the synchronization group. This eliminates the need to perform reverse synchronization for each share individually, improving the efficiency and accuracy of data synchronization.</li>
     * <li>Currently, only standard, enhanced, and compute-optimized instance cloud storage gateways support the express synchronization feature.</li>
     * <li>Confirm that you have created a file gateway and added a cache. If not, create a file gateway and add a cache.</li>
     * <li>Confirm that you have created an OSS bucket and configured an NFS or SMB share between the file gateway and the OSS bucket.</li>
     * <li>You can invoke the DescribeSharesBucketInfoForExpressSync operation to query the information about buckets that can be added to an express synchronization group.</li>
     * <li>Confirm that you have activated Simple Message Queue (formerly MNS) and completed the authorization.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates an express synchronization group.</p>
     * 
     * @param request CreateExpressSyncRequest
     * @return CreateExpressSyncResponse
     */
    public CreateExpressSyncResponse createExpressSync(CreateExpressSyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createExpressSyncWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you invoke this operation, take note of the following items:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before you invoke this operation.&lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Cloud Storage Gateway before you invoke this operation.</p>
     * <ul>
     * <li>You have registered an Alibaba Cloud account and completed real-name verification.</li>
     * <li>You have activated Cloud Storage Gateway.</li>
     * <li>You have an active VPC and vSwitch in the region where you want to create a cloud gateway.</li>
     * <li>You have an active Elastic Computing Service in the region where you want to create a cloud gateway, and the server belongs to the VPC that you created.</li>
     * <li>Before you create a gateway, make sure that you have created a gateway cluster. If you have not created a gateway cluster, you can invoke the <a href="https://help.aliyun.com/document_detail/170260.html">CreateStorageBundle</a> operation to create one.</li>
     * <li>If the billing method of your gateway is subscription, you must use the purchase URL returned in the response to purchase the gateway after you invoke this operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a subscription or pay-as-you-go gateway.</p>
     * 
     * @param request CreateGatewayRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGatewayResponse
     */
    public CreateGatewayResponse createGatewayWithOptions(CreateGatewayRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.category)) {
            query.put("Category", request.category);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayClass)) {
            query.put("GatewayClass", request.gatewayClass);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.location)) {
            query.put("Location", request.location);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.postPaid)) {
            query.put("PostPaid", request.postPaid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.publicNetworkBandwidth)) {
            query.put("PublicNetworkBandwidth", request.publicNetworkBandwidth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.releaseAfterExpiration)) {
            query.put("ReleaseAfterExpiration", request.releaseAfterExpiration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceRegionId)) {
            query.put("ResourceRegionId", request.resourceRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.secondaryVSwitchId)) {
            query.put("SecondaryVSwitchId", request.secondaryVSwitchId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageBundleId)) {
            query.put("StorageBundleId", request.storageBundleId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.untrustedEnvId)) {
            query.put("UntrustedEnvId", request.untrustedEnvId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.untrustedEnvInstanceType)) {
            query.put("UntrustedEnvInstanceType", request.untrustedEnvInstanceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.vSwitchId)) {
            query.put("VSwitchId", request.vSwitchId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGateway"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGatewayResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you invoke this operation, take note of the following items:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before you invoke this operation.&lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Cloud Storage Gateway before you invoke this operation.</p>
     * <ul>
     * <li>You have registered an Alibaba Cloud account and completed real-name verification.</li>
     * <li>You have activated Cloud Storage Gateway.</li>
     * <li>You have an active VPC and vSwitch in the region where you want to create a cloud gateway.</li>
     * <li>You have an active Elastic Computing Service in the region where you want to create a cloud gateway, and the server belongs to the VPC that you created.</li>
     * <li>Before you create a gateway, make sure that you have created a gateway cluster. If you have not created a gateway cluster, you can invoke the <a href="https://help.aliyun.com/document_detail/170260.html">CreateStorageBundle</a> operation to create one.</li>
     * <li>If the billing method of your gateway is subscription, you must use the purchase URL returned in the response to purchase the gateway after you invoke this operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a subscription or pay-as-you-go gateway.</p>
     * 
     * @param request CreateGatewayRequest
     * @return CreateGatewayResponse
     */
    public CreateGatewayResponse createGateway(CreateGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createGatewayWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>A block gateway is created and deployed. If you use the cache mode, the gateway must have an unused cache disk. If you use the write-through mode, a cache disk is not required.</li>
     * <li>You have an Object Storage Service (OSS) bucket.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a block volume (iSCSI) under a block gateway.</p>
     * 
     * @param request CreateGatewayBlockVolumeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGatewayBlockVolumeResponse
     */
    public CreateGatewayBlockVolumeResponse createGatewayBlockVolumeWithOptions(CreateGatewayBlockVolumeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cacheMode)) {
            query.put("CacheMode", request.cacheMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chapEnabled)) {
            query.put("ChapEnabled", request.chapEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chapInPassword)) {
            query.put("ChapInPassword", request.chapInPassword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chapInUser)) {
            query.put("ChapInUser", request.chapInUser);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chunkSize)) {
            query.put("ChunkSize", request.chunkSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.localFilePath)) {
            query.put("LocalFilePath", request.localFilePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketName)) {
            query.put("OssBucketName", request.ossBucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketRegionId)) {
            query.put("OssBucketRegionId", request.ossBucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketSsl)) {
            query.put("OssBucketSsl", request.ossBucketSsl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossEndpoint)) {
            query.put("OssEndpoint", request.ossEndpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.recovery)) {
            query.put("Recovery", request.recovery);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.size)) {
            query.put("Size", request.size);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.volumeProtocol)) {
            query.put("VolumeProtocol", request.volumeProtocol);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGatewayBlockVolume"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGatewayBlockVolumeResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>A block gateway is created and deployed. If you use the cache mode, the gateway must have an unused cache disk. If you use the write-through mode, a cache disk is not required.</li>
     * <li>You have an Object Storage Service (OSS) bucket.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a block volume (iSCSI) under a block gateway.</p>
     * 
     * @param request CreateGatewayBlockVolumeRequest
     * @return CreateGatewayBlockVolumeResponse
     */
    public CreateGatewayBlockVolumeResponse createGatewayBlockVolume(CreateGatewayBlockVolumeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createGatewayBlockVolumeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>This operation is valid only for online gateways.</li>
     * <li>If the gateway uses the subscription billing method, this operation returns a buyURL. The cache disk is automatically created after you complete the payment.</li>
     * <li>If the gateway uses the pay-as-you-go billing method, this operation returns the ID of the task that creates the cache disk.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a cache disk for a gateway.</p>
     * 
     * @param request CreateGatewayCacheDiskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGatewayCacheDiskResponse
     */
    public CreateGatewayCacheDiskResponse createGatewayCacheDiskWithOptions(CreateGatewayCacheDiskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cacheDiskCategory)) {
            query.put("CacheDiskCategory", request.cacheDiskCategory);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cacheDiskSizeInGB)) {
            query.put("CacheDiskSizeInGB", request.cacheDiskSizeInGB);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.performanceLevel)) {
            query.put("PerformanceLevel", request.performanceLevel);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGatewayCacheDisk"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGatewayCacheDiskResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>This operation is valid only for online gateways.</li>
     * <li>If the gateway uses the subscription billing method, this operation returns a buyURL. The cache disk is automatically created after you complete the payment.</li>
     * <li>If the gateway uses the pay-as-you-go billing method, this operation returns the ID of the task that creates the cache disk.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a cache disk for a gateway.</p>
     * 
     * @param request CreateGatewayCacheDiskRequest
     * @return CreateGatewayCacheDiskResponse
     */
    public CreateGatewayCacheDiskResponse createGatewayCacheDisk(CreateGatewayCacheDiskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createGatewayCacheDiskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>A file gateway is deployed and has an unused cache disk.</li>
     * <li>You have an Object Storage Service (OSS) bucket.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a file share on a file gateway.</p>
     * 
     * @param tmpReq CreateGatewayFileShareRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGatewayFileShareResponse
     */
    public CreateGatewayFileShareResponse createGatewayFileShareWithOptions(CreateGatewayFileShareRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        CreateGatewayFileShareShrinkRequest request = new CreateGatewayFileShareShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.bucketInfos)) {
            request.bucketInfosShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.bucketInfos, "BucketInfos", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessBasedEnumeration)) {
            query.put("AccessBasedEnumeration", request.accessBasedEnumeration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.backendLimit)) {
            query.put("BackendLimit", request.backendLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bindIPAddr)) {
            query.put("BindIPAddr", request.bindIPAddr);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.browsable)) {
            query.put("Browsable", request.browsable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketInfosShrink)) {
            query.put("BucketInfos", request.bucketInfosShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketStub)) {
            query.put("BucketStub", request.bucketStub);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bypassCacheRead)) {
            query.put("BypassCacheRead", request.bypassCacheRead);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cacheMode)) {
            query.put("CacheMode", request.cacheMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientSideCmk)) {
            query.put("ClientSideCmk", request.clientSideCmk);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientSideEncryption)) {
            query.put("ClientSideEncryption", request.clientSideEncryption);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.directIO)) {
            query.put("DirectIO", request.directIO);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.downloadLimit)) {
            query.put("DownloadLimit", request.downloadLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fastReclaim)) {
            query.put("FastReclaim", request.fastReclaim);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.frontendLimit)) {
            query.put("FrontendLimit", request.frontendLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ignoreDelete)) {
            query.put("IgnoreDelete", request.ignoreDelete);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inPlace)) {
            query.put("InPlace", request.inPlace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kmsRotatePeriod)) {
            query.put("KmsRotatePeriod", request.kmsRotatePeriod);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lagPeriod)) {
            query.put("LagPeriod", request.lagPeriod);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.localFilePath)) {
            query.put("LocalFilePath", request.localFilePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nfsV4Optimization)) {
            query.put("NfsV4Optimization", request.nfsV4Optimization);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketName)) {
            query.put("OssBucketName", request.ossBucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketRegionId)) {
            query.put("OssBucketRegionId", request.ossBucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketSsl)) {
            query.put("OssBucketSsl", request.ossBucketSsl);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossEndpoint)) {
            query.put("OssEndpoint", request.ossEndpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.partialSyncPaths)) {
            query.put("PartialSyncPaths", request.partialSyncPaths);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pathPrefix)) {
            query.put("PathPrefix", request.pathPrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pollingInterval)) {
            query.put("PollingInterval", request.pollingInterval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readOnlyClientList)) {
            query.put("ReadOnlyClientList", request.readOnlyClientList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readOnlyUserList)) {
            query.put("ReadOnlyUserList", request.readOnlyUserList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readWriteClientList)) {
            query.put("ReadWriteClientList", request.readWriteClientList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readWriteUserList)) {
            query.put("ReadWriteUserList", request.readWriteUserList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remoteSync)) {
            query.put("RemoteSync", request.remoteSync);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remoteSyncDownload)) {
            query.put("RemoteSyncDownload", request.remoteSyncDownload);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverSideAlgorithm)) {
            query.put("ServerSideAlgorithm", request.serverSideAlgorithm);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverSideCmk)) {
            query.put("ServerSideCmk", request.serverSideCmk);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverSideEncryption)) {
            query.put("ServerSideEncryption", request.serverSideEncryption);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shareProtocol)) {
            query.put("ShareProtocol", request.shareProtocol);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.squash)) {
            query.put("Squash", request.squash);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.supportArchive)) {
            query.put("SupportArchive", request.supportArchive);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transferAcceleration)) {
            query.put("TransferAcceleration", request.transferAcceleration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.windowsAcl)) {
            query.put("WindowsAcl", request.windowsAcl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGatewayFileShare"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGatewayFileShareResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>A file gateway is deployed and has an unused cache disk.</li>
     * <li>You have an Object Storage Service (OSS) bucket.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates a file share on a file gateway.</p>
     * 
     * @param request CreateGatewayFileShareRequest
     * @return CreateGatewayFileShareResponse
     */
    public CreateGatewayFileShareResponse createGatewayFileShare(CreateGatewayFileShareRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createGatewayFileShareWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates gateway log monitoring.</p>
     * 
     * @param request CreateGatewayLoggingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGatewayLoggingResponse
     */
    public CreateGatewayLoggingResponse createGatewayLoggingWithOptions(CreateGatewayLoggingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slsLogstore)) {
            query.put("SlsLogstore", request.slsLogstore);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.slsProject)) {
            query.put("SlsProject", request.slsProject);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGatewayLogging"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGatewayLoggingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates gateway log monitoring.</p>
     * 
     * @param request CreateGatewayLoggingRequest
     * @return CreateGatewayLoggingResponse
     */
    public CreateGatewayLoggingResponse createGatewayLogging(CreateGatewayLoggingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createGatewayLoggingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>If your Cloud Storage Gateway is connected to an AD server, this operation fails. In this case, you can create an SMB user on the AD server.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds an SMB user to a file gateway.</p>
     * 
     * @param request CreateGatewaySMBUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateGatewaySMBUserResponse
     */
    public CreateGatewaySMBUserResponse createGatewaySMBUserWithOptions(CreateGatewaySMBUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("Password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            query.put("Username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateGatewaySMBUser"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateGatewaySMBUserResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>If your Cloud Storage Gateway is connected to an AD server, this operation fails. In this case, you can create an SMB user on the AD server.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds an SMB user to a file gateway.</p>
     * 
     * @param request CreateGatewaySMBUserRequest
     * @return CreateGatewaySMBUserResponse
     */
    public CreateGatewaySMBUserResponse createGatewaySMBUser(CreateGatewaySMBUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createGatewaySMBUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a gateway cluster.</p>
     * 
     * @param request CreateStorageBundleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CreateStorageBundleResponse
     */
    public CreateStorageBundleResponse createStorageBundleWithOptions(CreateStorageBundleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.backendBucketRegionId)) {
            query.put("BackendBucketRegionId", request.backendBucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CreateStorageBundle"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CreateStorageBundleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a gateway cluster.</p>
     * 
     * @param request CreateStorageBundleRequest
     * @return CreateStorageBundleResponse
     */
    public CreateStorageBundleResponse createStorageBundle(CreateStorageBundleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.createStorageBundleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified express synchronization group.</p>
     * 
     * @param request DeleteExpressSyncRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteExpressSyncResponse
     */
    public DeleteExpressSyncResponse deleteExpressSyncWithOptions(DeleteExpressSyncRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expressSyncId)) {
            query.put("ExpressSyncId", request.expressSyncId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteExpressSync"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteExpressSyncResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified express synchronization group.</p>
     * 
     * @param request DeleteExpressSyncRequest
     * @return DeleteExpressSyncResponse
     */
    public DeleteExpressSyncResponse deleteExpressSync(DeleteExpressSyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteExpressSyncWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following when you invoke this operation:</p>
     * <ul>
     * <li>You can delete only pay-as-you-go gateways.</li>
     * <li>You can delete only gateways that are in the initialization (Initialized), Activated, Running, Unknown, Failed, or Stopped state.</li>
     * <li>If you have deleted the instance in the Cloud Storage Gateway console but the instance is still displayed in the Resource Management console, this may be caused by cached information or synchronization delays. Wait a moment for the system to automatically update the status. If the status is not updated after a long time, try refreshing the page or wait for automatic synchronization.<blockquote>
     * <p>Warning: Deleting a gateway causes a break in your business and data synchronization. Proceed with caution.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a pay-as-you-go gateway from its associated cluster.</p>
     * 
     * @param request DeleteGatewayRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewayResponse
     */
    public DeleteGatewayResponse deleteGatewayWithOptions(DeleteGatewayRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reasonDetail)) {
            query.put("ReasonDetail", request.reasonDetail);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reasonType)) {
            query.put("ReasonType", request.reasonType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGateway"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewayResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following when you invoke this operation:</p>
     * <ul>
     * <li>You can delete only pay-as-you-go gateways.</li>
     * <li>You can delete only gateways that are in the initialization (Initialized), Activated, Running, Unknown, Failed, or Stopped state.</li>
     * <li>If you have deleted the instance in the Cloud Storage Gateway console but the instance is still displayed in the Resource Management console, this may be caused by cached information or synchronization delays. Wait a moment for the system to automatically update the status. If the status is not updated after a long time, try refreshing the page or wait for automatic synchronization.<blockquote>
     * <p>Warning: Deleting a gateway causes a break in your business and data synchronization. Proceed with caution.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a pay-as-you-go gateway from its associated cluster.</p>
     * 
     * @param request DeleteGatewayRequest
     * @return DeleteGatewayResponse
     */
    public DeleteGatewayResponse deleteGateway(DeleteGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteGatewayWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified block volume of a block gateway.</p>
     * 
     * @param request DeleteGatewayBlockVolumesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewayBlockVolumesResponse
     */
    public DeleteGatewayBlockVolumesResponse deleteGatewayBlockVolumesWithOptions(DeleteGatewayBlockVolumesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isSourceDeletion)) {
            query.put("IsSourceDeletion", request.isSourceDeletion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGatewayBlockVolumes"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewayBlockVolumesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified block volume of a block gateway.</p>
     * 
     * @param request DeleteGatewayBlockVolumesRequest
     * @return DeleteGatewayBlockVolumesResponse
     */
    public DeleteGatewayBlockVolumesResponse deleteGatewayBlockVolumes(DeleteGatewayBlockVolumesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteGatewayBlockVolumesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>This operation is valid only for online gateways.</li>
     * <li>You can delete only pay-as-you-go cache disks.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a cache disk from a file gateway.</p>
     * 
     * @param request DeleteGatewayCacheDiskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewayCacheDiskResponse
     */
    public DeleteGatewayCacheDiskResponse deleteGatewayCacheDiskWithOptions(DeleteGatewayCacheDiskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.cacheId)) {
            query.put("CacheId", request.cacheId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.localFilePath)) {
            query.put("LocalFilePath", request.localFilePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGatewayCacheDisk"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewayCacheDiskResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>This operation is valid only for online gateways.</li>
     * <li>You can delete only pay-as-you-go cache disks.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a cache disk from a file gateway.</p>
     * 
     * @param request DeleteGatewayCacheDiskRequest
     * @return DeleteGatewayCacheDiskResponse
     */
    public DeleteGatewayCacheDiskResponse deleteGatewayCacheDisk(DeleteGatewayCacheDiskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteGatewayCacheDiskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <blockquote>
     * <p>Warning: </p>
     * </blockquote>
     * <ul>
     * <li>Deleting a file share interrupts services and data synchronization. Use this operation with caution.</li>
     * <li>Before you delete a Network File System (NFS) share, unmount it from the client. If you delete the share or the gateway before you unmount it, the mount target cannot be unmounted. Subsequent operations on the mount directory will freeze or become unresponsive.</li>
     * <li>Deleting a file share does not stop billing for the gateway. If you no longer need the gateway, call the <a href="https://help.aliyun.com/zh/csg/developer-reference/api-sgw-2018-05-11-deletegateway?spm=a2c4g.11186623.help-menu-53923.d_5_1_3_1_3.15947491Vl7Ja9%5C&scm=20140722.H_2874297._.OR_help-T_cn~zh-V_1">DeleteGateway</a> operation to delete the gateway and avoid further charges.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes one or more file shares from a file gateway.</p>
     * 
     * @param request DeleteGatewayFileSharesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewayFileSharesResponse
     */
    public DeleteGatewayFileSharesResponse deleteGatewayFileSharesWithOptions(DeleteGatewayFileSharesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.force)) {
            query.put("Force", request.force);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGatewayFileShares"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewayFileSharesResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <blockquote>
     * <p>Warning: </p>
     * </blockquote>
     * <ul>
     * <li>Deleting a file share interrupts services and data synchronization. Use this operation with caution.</li>
     * <li>Before you delete a Network File System (NFS) share, unmount it from the client. If you delete the share or the gateway before you unmount it, the mount target cannot be unmounted. Subsequent operations on the mount directory will freeze or become unresponsive.</li>
     * <li>Deleting a file share does not stop billing for the gateway. If you no longer need the gateway, call the <a href="https://help.aliyun.com/zh/csg/developer-reference/api-sgw-2018-05-11-deletegateway?spm=a2c4g.11186623.help-menu-53923.d_5_1_3_1_3.15947491Vl7Ja9%5C&scm=20140722.H_2874297._.OR_help-T_cn~zh-V_1">DeleteGateway</a> operation to delete the gateway and avoid further charges.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes one or more file shares from a file gateway.</p>
     * 
     * @param request DeleteGatewayFileSharesRequest
     * @return DeleteGatewayFileSharesResponse
     */
    public DeleteGatewayFileSharesResponse deleteGatewayFileShares(DeleteGatewayFileSharesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteGatewayFileSharesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following items when you call this operation:</p>
     * <ul>
     * <li>If you no longer need the log monitoring feature, you can call this operation to delete the specified log monitoring.</li>
     * <li>Make sure that you have created a Cloud Storage Gateway and created gateway log monitoring.</li>
     * <li>You can delete gateway log monitoring only when its status is Enabled or Disabled.
     *  &lt;props=&quot;china&quot;&gt;- You can call the <a href="https://www.alibabacloud.com/help/en/csg/developer-reference/api-describegatewaylogging">DescribeGatewayLogging</a> operation to query the status of gateway log monitoring.&lt;props=&quot;intl&quot;&gt;- You can call the <a href="https://www.alibabacloud.com/help/zh/csg/developer-reference/api-describegatewaylogging?spm=a2c63.p38356.0.0.19107582L1BU5t">DescribeGatewayLogging</a> operation to query the status of gateway log monitoring.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes gateway log monitoring.</p>
     * 
     * @param request DeleteGatewayLoggingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewayLoggingResponse
     */
    public DeleteGatewayLoggingResponse deleteGatewayLoggingWithOptions(DeleteGatewayLoggingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGatewayLogging"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewayLoggingResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following items when you call this operation:</p>
     * <ul>
     * <li>If you no longer need the log monitoring feature, you can call this operation to delete the specified log monitoring.</li>
     * <li>Make sure that you have created a Cloud Storage Gateway and created gateway log monitoring.</li>
     * <li>You can delete gateway log monitoring only when its status is Enabled or Disabled.
     *  &lt;props=&quot;china&quot;&gt;- You can call the <a href="https://www.alibabacloud.com/help/en/csg/developer-reference/api-describegatewaylogging">DescribeGatewayLogging</a> operation to query the status of gateway log monitoring.&lt;props=&quot;intl&quot;&gt;- You can call the <a href="https://www.alibabacloud.com/help/zh/csg/developer-reference/api-describegatewaylogging?spm=a2c63.p38356.0.0.19107582L1BU5t">DescribeGatewayLogging</a> operation to query the status of gateway log monitoring.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes gateway log monitoring.</p>
     * 
     * @param request DeleteGatewayLoggingRequest
     * @return DeleteGatewayLoggingResponse
     */
    public DeleteGatewayLoggingResponse deleteGatewayLogging(DeleteGatewayLoggingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteGatewayLoggingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li><p>Make sure that you have created a Cloud Storage Gateway. If you have not created one, you can call the CreateGateway operation to create a Cloud Storage Gateway.</p>
     * </li>
     * <li><p>If your Cloud Storage Gateway is connected to an AD server, this operation will fail. In this case, you can delete the SMB user on the AD server.</p>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified SMB user from a file gateway.</p>
     * 
     * @param request DeleteGatewaySMBUserRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteGatewaySMBUserResponse
     */
    public DeleteGatewaySMBUserResponse deleteGatewaySMBUserWithOptions(DeleteGatewaySMBUserRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            query.put("Username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteGatewaySMBUser"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteGatewaySMBUserResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li><p>Make sure that you have created a Cloud Storage Gateway. If you have not created one, you can call the CreateGateway operation to create a Cloud Storage Gateway.</p>
     * </li>
     * <li><p>If your Cloud Storage Gateway is connected to an AD server, this operation will fail. In this case, you can delete the SMB user on the AD server.</p>
     * </li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Deletes a specified SMB user from a file gateway.</p>
     * 
     * @param request DeleteGatewaySMBUserRequest
     * @return DeleteGatewaySMBUserResponse
     */
    public DeleteGatewaySMBUserResponse deleteGatewaySMBUser(DeleteGatewaySMBUserRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteGatewaySMBUserWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified gateway cluster. If the gateway cluster contains online or offline cloud storage gateways, delete all gateways before deleting the gateway cluster.</p>
     * 
     * @param request DeleteStorageBundleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeleteStorageBundleResponse
     */
    public DeleteStorageBundleResponse deleteStorageBundleWithOptions(DeleteStorageBundleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageBundleId)) {
            query.put("StorageBundleId", request.storageBundleId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeleteStorageBundle"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeleteStorageBundleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Deletes a specified gateway cluster. If the gateway cluster contains online or offline cloud storage gateways, delete all gateways before deleting the gateway cluster.</p>
     * 
     * @param request DeleteStorageBundleRequest
     * @return DeleteStorageBundleResponse
     */
    public DeleteStorageBundleResponse deleteStorageBundle(DeleteStorageBundleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deleteStorageBundleWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>This operation supports only pay-as-you-go cloud-based file gateways.</li>
     * <li>You can deploy only cloud-based file gateways that are in the Initialized status.</li>
     * <li>After the gateway is deployed, you can call the DescribeGateway operation to query the status of the gateway. The gateway is successfully deployed if its status is Running.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>You can call the DeployGateway operation to deploy a pay-as-you-go gateway.</p>
     * 
     * @param request DeployGatewayRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DeployGatewayResponse
     */
    public DeployGatewayResponse deployGatewayWithOptions(DeployGatewayRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayClass)) {
            query.put("GatewayClass", request.gatewayClass);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DeployGateway"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DeployGatewayResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>This operation supports only pay-as-you-go cloud-based file gateways.</li>
     * <li>You can deploy only cloud-based file gateways that are in the Initialized status.</li>
     * <li>After the gateway is deployed, you can call the DescribeGateway operation to query the status of the gateway. The gateway is successfully deployed if its status is Running.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>You can call the DeployGateway operation to deploy a pay-as-you-go gateway.</p>
     * 
     * @param request DeployGatewayRequest
     * @return DeployGatewayResponse
     */
    public DeployGatewayResponse deployGateway(DeployGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.deployGatewayWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the account configuration information.</p>
     * 
     * @param request DescribeAccountConfigRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeAccountConfigResponse
     */
    public DescribeAccountConfigResponse describeAccountConfigWithOptions(DescribeAccountConfigRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeAccountConfig"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeAccountConfigResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the account configuration information.</p>
     * 
     * @param request DescribeAccountConfigRequest
     * @return DescribeAccountConfigResponse
     */
    public DescribeAccountConfigResponse describeAccountConfig(DescribeAccountConfigRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeAccountConfigWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries for shares that are associated with an express synchronization group or can be added to the group. The returned information includes details such as the gateway name, cluster ID, and share name.</p>
     * 
     * @param request DescribeExpressSyncSharesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeExpressSyncSharesResponse
     */
    public DescribeExpressSyncSharesResponse describeExpressSyncSharesWithOptions(DescribeExpressSyncSharesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expressSyncIds)) {
            query.put("ExpressSyncIds", request.expressSyncIds);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isExternal)) {
            query.put("IsExternal", request.isExternal);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeExpressSyncShares"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeExpressSyncSharesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries for shares that are associated with an express synchronization group or can be added to the group. The returned information includes details such as the gateway name, cluster ID, and share name.</p>
     * 
     * @param request DescribeExpressSyncSharesRequest
     * @return DescribeExpressSyncSharesResponse
     */
    public DescribeExpressSyncSharesResponse describeExpressSyncShares(DescribeExpressSyncSharesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeExpressSyncSharesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of express synchronization groups, including the express synchronization group name, express synchronization group ID, and bucket name.</p>
     * 
     * @param request DescribeExpressSyncsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeExpressSyncsResponse
     */
    public DescribeExpressSyncsResponse describeExpressSyncsWithOptions(DescribeExpressSyncsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.bucketName)) {
            query.put("BucketName", request.bucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bucketPrefix)) {
            query.put("BucketPrefix", request.bucketPrefix);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeExpressSyncs"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeExpressSyncsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of express synchronization groups, including the express synchronization group name, express synchronization group ID, and bucket name.</p>
     * 
     * @param request DescribeExpressSyncsRequest
     * @return DescribeExpressSyncsResponse
     */
    public DescribeExpressSyncsResponse describeExpressSyncs(DescribeExpressSyncsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeExpressSyncsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following items when you call this operation:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before calling this operation.
     * &lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Cloud Storage Gateway before calling this operation.</p>
     * <ul>
     * <li>If you need to purchase a gateway, you can use the purchase URL or renewal URL returned by this operation to purchase or renew the gateway.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the basic information of a specified gateway, including details such as the gateway status and type.</p>
     * 
     * @param request DescribeGatewayRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayResponse
     */
    public DescribeGatewayResponse describeGatewayWithOptions(DescribeGatewayRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGateway"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>Take note of the following items when you call this operation:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before calling this operation.
     * &lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods and pricing of Cloud Storage Gateway before calling this operation.</p>
     * <ul>
     * <li>If you need to purchase a gateway, you can use the purchase URL or renewal URL returned by this operation to purchase or renew the gateway.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the basic information of a specified gateway, including details such as the gateway status and type.</p>
     * 
     * @param request DescribeGatewayRequest
     * @return DescribeGatewayResponse
     */
    public DescribeGatewayResponse describeGateway(DescribeGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the AD server information configured on the gateway.</p>
     * 
     * @param request DescribeGatewayADInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayADInfoResponse
     */
    public DescribeGatewayADInfoResponse describeGatewayADInfoWithOptions(DescribeGatewayADInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayADInfo"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayADInfoResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the AD server information configured on the gateway.</p>
     * 
     * @param request DescribeGatewayADInfoRequest
     * @return DescribeGatewayADInfoResponse
     */
    public DescribeGatewayADInfoResponse describeGatewayADInfo(DescribeGatewayADInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayADInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>**</p>
     * 
     * <b>summary</b> : 
     * <p>Queries details about iSCSI gateway volumes, such as operation status, data transfer, address, capacity, port, CHAP, OSS Bucket SSL, LUN ID, and volume status.</p>
     * 
     * @param request DescribeGatewayBlockVolumesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayBlockVolumesResponse
     */
    public DescribeGatewayBlockVolumesResponse describeGatewayBlockVolumesWithOptions(DescribeGatewayBlockVolumesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.refresh)) {
            query.put("Refresh", request.refresh);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayBlockVolumes"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayBlockVolumesResponse());
    }

    /**
     * <b>description</b> :
     * <p>**</p>
     * 
     * <b>summary</b> : 
     * <p>Queries details about iSCSI gateway volumes, such as operation status, data transfer, address, capacity, port, CHAP, OSS Bucket SSL, LUN ID, and volume status.</p>
     * 
     * @param request DescribeGatewayBlockVolumesRequest
     * @return DescribeGatewayBlockVolumesResponse
     */
    public DescribeGatewayBlockVolumesResponse describeGatewayBlockVolumes(DescribeGatewayBlockVolumesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayBlockVolumesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>Make sure that you understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5%5C&aly_as=C81M1m5N#/hcs_sgw/detail">prices</a> of Cloud Storage Gateway.
     * &lt;props=&quot;intl&quot;&gt;</li>
     * <li>Make sure that you understand the billing methods and prices of Cloud Storage Gateway.</li>
     * <li>You can use the renewal link that is returned by this operation to renew your gateway.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries information about cache disks, such as size and type.</p>
     * 
     * @param request DescribeGatewayCachesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayCachesResponse
     */
    public DescribeGatewayCachesResponse describeGatewayCachesWithOptions(DescribeGatewayCachesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayCaches"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayCachesResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>Make sure that you understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5%5C&aly_as=C81M1m5N#/hcs_sgw/detail">prices</a> of Cloud Storage Gateway.
     * &lt;props=&quot;intl&quot;&gt;</li>
     * <li>Make sure that you understand the billing methods and prices of Cloud Storage Gateway.</li>
     * <li>You can use the renewal link that is returned by this operation to renew your gateway.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries information about cache disks, such as size and type.</p>
     * 
     * @param request DescribeGatewayCachesRequest
     * @return DescribeGatewayCachesResponse
     */
    public DescribeGatewayCachesResponse describeGatewayCaches(DescribeGatewayCachesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayCachesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the available gateway categories.</p>
     * 
     * @param request DescribeGatewayCategoriesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayCategoriesResponse
     */
    public DescribeGatewayCategoriesResponse describeGatewayCategoriesWithOptions(DescribeGatewayCategoriesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayLocation)) {
            query.put("GatewayLocation", request.gatewayLocation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayCategories"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayCategoriesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the available gateway categories.</p>
     * 
     * @param request DescribeGatewayCategoriesRequest
     * @return DescribeGatewayCategoriesResponse
     */
    public DescribeGatewayCategoriesResponse describeGatewayCategories(DescribeGatewayCategoriesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayCategoriesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries available gateway editions.</p>
     * 
     * @param request DescribeGatewayClassesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayClassesResponse
     */
    public DescribeGatewayClassesResponse describeGatewayClassesWithOptions(DescribeGatewayClassesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayClasses"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayClassesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries available gateway editions.</p>
     * 
     * @param request DescribeGatewayClassesRequest
     * @return DescribeGatewayClassesResponse
     */
    public DescribeGatewayClassesResponse describeGatewayClasses(DescribeGatewayClassesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayClassesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>You can call the DescribeGatewayDNS operation to query the DNS servers that are configured on a gateway.</p>
     * 
     * @param request DescribeGatewayDNSRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayDNSResponse
     */
    public DescribeGatewayDNSResponse describeGatewayDNSWithOptions(DescribeGatewayDNSRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayDNS"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayDNSResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>You can call the DescribeGatewayDNS operation to query the DNS servers that are configured on a gateway.</p>
     * 
     * @param request DescribeGatewayDNSRequest
     * @return DescribeGatewayDNSResponse
     */
    public DescribeGatewayDNSResponse describeGatewayDNS(DescribeGatewayDNSRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayDNSWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the configuration information of file shares on a file gateway.</p>
     * 
     * @param request DescribeGatewayFileSharesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayFileSharesResponse
     */
    public DescribeGatewayFileSharesResponse describeGatewayFileSharesWithOptions(DescribeGatewayFileSharesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.refresh)) {
            query.put("Refresh", request.refresh);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayFileShares"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayFileSharesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Retrieves the configuration information of file shares on a file gateway.</p>
     * 
     * @param request DescribeGatewayFileSharesRequest
     * @return DescribeGatewayFileSharesResponse
     */
    public DescribeGatewayFileSharesResponse describeGatewayFileShares(DescribeGatewayFileSharesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayFileSharesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the status of a single file in a file gateway\&quot;s file share.</p>
     * 
     * @param request DescribeGatewayFileStatusRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayFileStatusResponse
     */
    public DescribeGatewayFileStatusResponse describeGatewayFileStatusWithOptions(DescribeGatewayFileStatusRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.filePath)) {
            query.put("FilePath", request.filePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayFileStatus"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayFileStatusResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the status of a single file in a file gateway\&quot;s file share.</p>
     * 
     * @param request DescribeGatewayFileStatusRequest
     * @return DescribeGatewayFileStatusResponse
     */
    public DescribeGatewayFileStatusResponse describeGatewayFileStatus(DescribeGatewayFileStatusRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayFileStatusWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries information about on-premises gateway images, including the names and descriptions of the images.</p>
     * 
     * @param request DescribeGatewayImagesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayImagesResponse
     */
    public DescribeGatewayImagesResponse describeGatewayImagesWithOptions(DescribeGatewayImagesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.type)) {
            query.put("Type", request.type);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayImages"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayImagesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries information about on-premises gateway images, including the names and descriptions of the images.</p>
     * 
     * @param request DescribeGatewayImagesRequest
     * @return DescribeGatewayImagesResponse
     */
    public DescribeGatewayImagesResponse describeGatewayImages(DescribeGatewayImagesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayImagesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of gateway locations.</p>
     * 
     * @param request DescribeGatewayLocationsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayLocationsResponse
     */
    public DescribeGatewayLocationsResponse describeGatewayLocationsWithOptions(DescribeGatewayLocationsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayLocations"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayLocationsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of gateway locations.</p>
     * 
     * @param request DescribeGatewayLocationsRequest
     * @return DescribeGatewayLocationsResponse
     */
    public DescribeGatewayLocationsResponse describeGatewayLocations(DescribeGatewayLocationsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayLocationsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the logging configurations of a gateway, including the logging status, Simple Log Service (SLS) project name, and Logstore name.</p>
     * 
     * @param request DescribeGatewayLoggingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayLoggingResponse
     */
    public DescribeGatewayLoggingResponse describeGatewayLoggingWithOptions(DescribeGatewayLoggingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayLogging"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayLoggingResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the logging configurations of a gateway, including the logging status, Simple Log Service (SLS) project name, and Logstore name.</p>
     * 
     * @param request DescribeGatewayLoggingRequest
     * @return DescribeGatewayLoggingResponse
     */
    public DescribeGatewayLoggingResponse describeGatewayLogging(DescribeGatewayLoggingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayLoggingWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the upgradable specifications of an online gateway.</p>
     * 
     * @param request DescribeGatewayModificationClassesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayModificationClassesResponse
     */
    public DescribeGatewayModificationClassesResponse describeGatewayModificationClassesWithOptions(DescribeGatewayModificationClassesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayModificationClasses"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayModificationClassesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the upgradable specifications of an online gateway.</p>
     * 
     * @param request DescribeGatewayModificationClassesRequest
     * @return DescribeGatewayModificationClassesResponse
     */
    public DescribeGatewayModificationClassesResponse describeGatewayModificationClasses(DescribeGatewayModificationClassesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayModificationClassesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the NFS clients for a file gateway.</p>
     * 
     * @param request DescribeGatewayNFSClientsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayNFSClientsResponse
     */
    public DescribeGatewayNFSClientsResponse describeGatewayNFSClientsWithOptions(DescribeGatewayNFSClientsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayNFSClients"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayNFSClientsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the NFS clients for a file gateway.</p>
     * 
     * @param request DescribeGatewayNFSClientsRequest
     * @return DescribeGatewayNFSClientsResponse
     */
    public DescribeGatewayNFSClientsResponse describeGatewayNFSClients(DescribeGatewayNFSClientsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayNFSClientsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of SMB-mounted clients in a file gateway.</p>
     * 
     * @param request DescribeGatewaySMBClientsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewaySMBClientsResponse
     */
    public DescribeGatewaySMBClientsResponse describeGatewaySMBClientsWithOptions(DescribeGatewaySMBClientsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewaySMBClients"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewaySMBClientsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of SMB-mounted clients in a file gateway.</p>
     * 
     * @param request DescribeGatewaySMBClientsRequest
     * @return DescribeGatewaySMBClientsResponse
     */
    public DescribeGatewaySMBClientsResponse describeGatewaySMBClients(DescribeGatewaySMBClientsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewaySMBClientsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the SMB security level configuration of a gateway.</p>
     * 
     * @param request DescribeGatewaySMBSecurityStrategyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewaySMBSecurityStrategyResponse
     */
    public DescribeGatewaySMBSecurityStrategyResponse describeGatewaySMBSecurityStrategyWithOptions(DescribeGatewaySMBSecurityStrategyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewaySMBSecurityStrategy"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewaySMBSecurityStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the SMB security level configuration of a gateway.</p>
     * 
     * @param request DescribeGatewaySMBSecurityStrategyRequest
     * @return DescribeGatewaySMBSecurityStrategyResponse
     */
    public DescribeGatewaySMBSecurityStrategyResponse describeGatewaySMBSecurityStrategy(DescribeGatewaySMBSecurityStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewaySMBSecurityStrategyWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>If you have added an Active Directory (AD) server to your Cloud Storage Gateway, this operation returns the list of SMB users on the server.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of SMB usernames on a file gateway.</p>
     * 
     * @param request DescribeGatewaySMBUsersRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewaySMBUsersResponse
     */
    public DescribeGatewaySMBUsersResponse describeGatewaySMBUsersWithOptions(DescribeGatewaySMBUsersRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewaySMBUsers"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewaySMBUsersResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>If you have added an Active Directory (AD) server to your Cloud Storage Gateway, this operation returns the list of SMB users on the server.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Queries the list of SMB usernames on a file gateway.</p>
     * 
     * @param request DescribeGatewaySMBUsersRequest
     * @return DescribeGatewaySMBUsersResponse
     */
    public DescribeGatewaySMBUsersResponse describeGatewaySMBUsers(DescribeGatewaySMBUsersRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewaySMBUsersWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the available gateway types for a specified location.</p>
     * 
     * @param request DescribeGatewayTypesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewayTypesResponse
     */
    public DescribeGatewayTypesResponse describeGatewayTypesWithOptions(DescribeGatewayTypesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayLocation)) {
            query.put("GatewayLocation", request.gatewayLocation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGatewayTypes"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewayTypesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the available gateway types for a specified location.</p>
     * 
     * @param request DescribeGatewayTypesRequest
     * @return DescribeGatewayTypesResponse
     */
    public DescribeGatewayTypesResponse describeGatewayTypes(DescribeGatewayTypesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewayTypesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of gateways, including the gateway IDs and gateway names.</p>
     * 
     * @param request DescribeGatewaysRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeGatewaysResponse
     */
    public DescribeGatewaysResponse describeGatewaysWithOptions(DescribeGatewaysRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceRegionId)) {
            query.put("ResourceRegionId", request.resourceRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageBundleId)) {
            query.put("StorageBundleId", request.storageBundleId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeGateways"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeGatewaysResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of gateways, including the gateway IDs and gateway names.</p>
     * 
     * @param request DescribeGatewaysRequest
     * @return DescribeGatewaysResponse
     */
    public DescribeGatewaysResponse describeGateways(DescribeGatewaysRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeGatewaysWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>You can call the DescribeRegions operation to query the valid regions for gateways.</p>
     * 
     * @param request DescribeRegionsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegionsWithOptions(DescribeRegionsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeRegions"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeRegionsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>You can call the DescribeRegions operation to query the valid regions for gateways.</p>
     * 
     * @param request DescribeRegionsRequest
     * @return DescribeRegionsResponse
     */
    public DescribeRegionsResponse describeRegions(DescribeRegionsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeRegionsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries information about a gateway cluster, including its region, timestamp, name, and description.</p>
     * 
     * @param request DescribeStorageBundleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeStorageBundleResponse
     */
    public DescribeStorageBundleResponse describeStorageBundleWithOptions(DescribeStorageBundleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageBundleId)) {
            query.put("StorageBundleId", request.storageBundleId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeStorageBundle"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeStorageBundleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries information about a gateway cluster, including its region, timestamp, name, and description.</p>
     * 
     * @param request DescribeStorageBundleRequest
     * @return DescribeStorageBundleResponse
     */
    public DescribeStorageBundleResponse describeStorageBundle(DescribeStorageBundleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeStorageBundleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries information about storage bundles, including their names, descriptions, and creation time.</p>
     * 
     * @param request DescribeStorageBundlesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeStorageBundlesResponse
     */
    public DescribeStorageBundlesResponse describeStorageBundlesWithOptions(DescribeStorageBundlesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.backendBucketRegionId)) {
            query.put("BackendBucketRegionId", request.backendBucketRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeStorageBundles"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeStorageBundlesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries information about storage bundles, including their names, descriptions, and creation time.</p>
     * 
     * @param request DescribeStorageBundlesRequest
     * @return DescribeStorageBundlesResponse
     */
    public DescribeStorageBundlesResponse describeStorageBundles(DescribeStorageBundlesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeStorageBundlesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified task, including the task progress and name.</p>
     * 
     * @param request DescribeTasksRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DescribeTasksResponse
     */
    public DescribeTasksResponse describeTasksWithOptions(DescribeTasksRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetId)) {
            query.put("TargetId", request.targetId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.taskId)) {
            query.put("TaskId", request.taskId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DescribeTasks"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DescribeTasksResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a specified task, including the task progress and name.</p>
     * 
     * @param request DescribeTasksRequest
     * @return DescribeTasksResponse
     */
    public DescribeTasksResponse describeTasks(DescribeTasksRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.describeTasksWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You can call this operation to temporarily disable the log monitoring feature for a gateway.</li>
     * <li>Make sure that you have created a Cloud Storage Gateway and enabled the log monitoring feature for it. The status of the log monitoring feature must be Enabled.</li>
     * <li>You can call the DescribeGatewayLogging operation to query the status of the log monitoring feature for a gateway.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Disables the log monitoring feature for a gateway.</p>
     * 
     * @param request DisableGatewayLoggingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return DisableGatewayLoggingResponse
     */
    public DisableGatewayLoggingResponse disableGatewayLoggingWithOptions(DisableGatewayLoggingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "DisableGatewayLogging"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new DisableGatewayLoggingResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You can call this operation to temporarily disable the log monitoring feature for a gateway.</li>
     * <li>Make sure that you have created a Cloud Storage Gateway and enabled the log monitoring feature for it. The status of the log monitoring feature must be Enabled.</li>
     * <li>You can call the DescribeGatewayLogging operation to query the status of the log monitoring feature for a gateway.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Disables the log monitoring feature for a gateway.</p>
     * 
     * @param request DisableGatewayLoggingRequest
     * @return DisableGatewayLoggingResponse
     */
    public DisableGatewayLoggingResponse disableGatewayLogging(DisableGatewayLoggingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.disableGatewayLoggingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You can call this operation to enable the log monitoring feature for a specified gateway.</li>
     * <li>Make sure that a Cloud Storage Gateway is created and that the log monitoring feature for the gateway is in the Disabled state.</li>
     * <li>You can call the DescribeGatewayLogging operation to query the status of gateway log monitoring.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Enables log monitoring for a gateway.</p>
     * 
     * @param request EnableGatewayLoggingRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return EnableGatewayLoggingResponse
     */
    public EnableGatewayLoggingResponse enableGatewayLoggingWithOptions(EnableGatewayLoggingRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "EnableGatewayLogging"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new EnableGatewayLoggingResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Description</h3>
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You can call this operation to enable the log monitoring feature for a specified gateway.</li>
     * <li>Make sure that a Cloud Storage Gateway is created and that the log monitoring feature for the gateway is in the Disabled state.</li>
     * <li>You can call the DescribeGatewayLogging operation to query the status of gateway log monitoring.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Enables log monitoring for a gateway.</p>
     * 
     * @param request EnableGatewayLoggingRequest
     * @return EnableGatewayLoggingResponse
     */
    public EnableGatewayLoggingResponse enableGatewayLogging(EnableGatewayLoggingRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.enableGatewayLoggingWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you are familiar with the billing and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5%5C&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway. &lt;props=&quot;intl&quot;&gt;Before you call this operation, make sure that you are familiar with the billing and pricing of Cloud Storage Gateway.</p>
     * <ul>
     * <li>Make sure that a cache disk is created. You can use the purchase URL returned by this operation to complete the payment and expand the cache disk.</li>
     * <li>The maximum cache disk capacity is 4 TB for a Basic gateway, 8 TB for a Medium gateway, and 32 TB for an Enhanced or Performance gateway.</li>
     * <li>Cloud Storage Gateway lets you scale out cache disks, but you cannot scale them in.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Expands the cache disk of a Cloud Storage Gateway.</p>
     * 
     * @param request ExpandCacheDiskRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExpandCacheDiskResponse
     */
    public ExpandCacheDiskResponse expandCacheDiskWithOptions(ExpandCacheDiskRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.localFilePath)) {
            query.put("LocalFilePath", request.localFilePath);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newSizeInGB)) {
            query.put("NewSizeInGB", request.newSizeInGB);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExpandCacheDisk"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExpandCacheDiskResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;Before you call this operation, make sure that you are familiar with the billing and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5%5C&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway. &lt;props=&quot;intl&quot;&gt;Before you call this operation, make sure that you are familiar with the billing and pricing of Cloud Storage Gateway.</p>
     * <ul>
     * <li>Make sure that a cache disk is created. You can use the purchase URL returned by this operation to complete the payment and expand the cache disk.</li>
     * <li>The maximum cache disk capacity is 4 TB for a Basic gateway, 8 TB for a Medium gateway, and 32 TB for an Enhanced or Performance gateway.</li>
     * <li>Cloud Storage Gateway lets you scale out cache disks, but you cannot scale them in.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Expands the cache disk of a Cloud Storage Gateway.</p>
     * 
     * @param request ExpandCacheDiskRequest
     * @return ExpandCacheDiskResponse
     */
    public ExpandCacheDiskResponse expandCacheDisk(ExpandCacheDiskRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.expandCacheDiskWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, take note of the following information:
     * In the virtual environment where the on-premises gateway is installed, you must first increase the capacity of the cache disk that corresponds to the share.</p>
     * 
     * <b>summary</b> : 
     * <p>Increases the capacity of a share for an on-premises gateway.</p>
     * 
     * @param request ExpandGatewayFileShareRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExpandGatewayFileShareResponse
     */
    public ExpandGatewayFileShareResponse expandGatewayFileShareWithOptions(ExpandGatewayFileShareRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExpandGatewayFileShare"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExpandGatewayFileShareResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, take note of the following information:
     * In the virtual environment where the on-premises gateway is installed, you must first increase the capacity of the cache disk that corresponds to the share.</p>
     * 
     * <b>summary</b> : 
     * <p>Increases the capacity of a share for an on-premises gateway.</p>
     * 
     * @param request ExpandGatewayFileShareRequest
     * @return ExpandGatewayFileShareResponse
     */
    public ExpandGatewayFileShareResponse expandGatewayFileShare(ExpandGatewayFileShareRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.expandGatewayFileShareWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:
     * If the gateway and the target OSS bucket are in different regions, you must call this operation to expand the public bandwidth for cross-region mounting.</p>
     * 
     * <b>summary</b> : 
     * <p>Expands the public bandwidth of a gateway.</p>
     * 
     * @param request ExpandGatewayNetworkBandwidthRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ExpandGatewayNetworkBandwidthResponse
     */
    public ExpandGatewayNetworkBandwidthResponse expandGatewayNetworkBandwidthWithOptions(ExpandGatewayNetworkBandwidthRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.newNetworkBandwidth)) {
            query.put("NewNetworkBandwidth", request.newNetworkBandwidth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ExpandGatewayNetworkBandwidth"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ExpandGatewayNetworkBandwidthResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:
     * If the gateway and the target OSS bucket are in different regions, you must call this operation to expand the public bandwidth for cross-region mounting.</p>
     * 
     * <b>summary</b> : 
     * <p>Expands the public bandwidth of a gateway.</p>
     * 
     * @param request ExpandGatewayNetworkBandwidthRequest
     * @return ExpandGatewayNetworkBandwidthResponse
     */
    public ExpandGatewayNetworkBandwidthResponse expandGatewayNetworkBandwidth(ExpandGatewayNetworkBandwidthRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.expandGatewayNetworkBandwidthWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists gateway alert events.</p>
     * 
     * @param request ListAlertEventsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListAlertEventsResponse
     */
    public ListAlertEventsResponse listAlertEventsWithOptions(ListAlertEventsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.firstTriggerTimestampEndTime)) {
            query.put("FirstTriggerTimestampEndTime", request.firstTriggerTimestampEndTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.firstTriggerTimestampStartTime)) {
            query.put("FirstTriggerTimestampStartTime", request.firstTriggerTimestampStartTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayRegionId)) {
            query.put("GatewayRegionId", request.gatewayRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNumber)) {
            query.put("PageNumber", request.pageNumber);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shareIndexId)) {
            query.put("ShareIndexId", request.shareIndexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            query.put("Status", request.status);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListAlertEvents"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListAlertEventsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists gateway alert events.</p>
     * 
     * @param request ListAlertEventsRequest
     * @return ListAlertEventsResponse
     */
    public ListAlertEventsResponse listAlertEvents(ListAlertEventsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listAlertEventsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the tags attached to one or more gateways.</p>
     * 
     * @param request ListTagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResourcesWithOptions(ListTagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceRegionId)) {
            query.put("ResourceRegionId", request.resourceRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTagResources"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagResourcesResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Lists the tags attached to one or more gateways.</p>
     * 
     * @param request ListTagResourcesRequest
     * @return ListTagResourcesResponse
     */
    public ListTagResourcesResponse listTagResources(ListTagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a specified gateway\&quot;s basic information, including its name and description.</p>
     * 
     * @param request ModifyGatewayRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyGatewayResponse
     */
    public ModifyGatewayResponse modifyGatewayWithOptions(ModifyGatewayRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyGateway"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyGatewayResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies a specified gateway\&quot;s basic information, including its name and description.</p>
     * 
     * @param request ModifyGatewayRequest
     * @return ModifyGatewayResponse
     */
    public ModifyGatewayResponse modifyGateway(ModifyGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyGatewayWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before you call this operation.
     * &lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods of Cloud Storage Gateway before you call this operation.</p>
     * <ul>
     * <li>If your gateway uses the subscription billing method, you must use the purchase link returned in the response to complete the purchase and upgrade the gateway specifications.</li>
     * <li>You can call the DescribeGatewayModificationClasses operation to query the specifications to which a specified online gateway can be upgraded.</li>
     * <li>You can only upgrade an online gateway to a supported higher specification. You cannot downgrade an online gateway.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Upgrades the specifications of an online gateway.</p>
     * 
     * @param request ModifyGatewayClassRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyGatewayClassResponse
     */
    public ModifyGatewayClassResponse modifyGatewayClassWithOptions(ModifyGatewayClassRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayClass)) {
            query.put("GatewayClass", request.gatewayClass);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyGatewayClass"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyGatewayClassResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <p>When you call this operation, note the following:
     * &lt;props=&quot;china&quot;&gt;- Make sure that you fully understand the billing methods and <a href="https://www.aliyun.com/price/product?spm=5176.144914.752642.btn2.1fea7d70I6QIr5&aly_as=C81M1m5N#/hcs_sgw/detail">pricing</a> of Cloud Storage Gateway before you call this operation.
     * &lt;props=&quot;intl&quot;&gt;- Make sure that you fully understand the billing methods of Cloud Storage Gateway before you call this operation.</p>
     * <ul>
     * <li>If your gateway uses the subscription billing method, you must use the purchase link returned in the response to complete the purchase and upgrade the gateway specifications.</li>
     * <li>You can call the DescribeGatewayModificationClasses operation to query the specifications to which a specified online gateway can be upgraded.</li>
     * <li>You can only upgrade an online gateway to a supported higher specification. You cannot downgrade an online gateway.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Upgrades the specifications of an online gateway.</p>
     * 
     * @param request ModifyGatewayClassRequest
     * @return ModifyGatewayClassResponse
     */
    public ModifyGatewayClassResponse modifyGatewayClass(ModifyGatewayClassRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyGatewayClassWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the watermark for a gateway file share.</p>
     * 
     * @param request ModifyGatewayFileShareWatermarkRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyGatewayFileShareWatermarkResponse
     */
    public ModifyGatewayFileShareWatermarkResponse modifyGatewayFileShareWatermarkWithOptions(ModifyGatewayFileShareWatermarkRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.watermark)) {
            query.put("Watermark", request.watermark);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyGatewayFileShareWatermark"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyGatewayFileShareWatermarkResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the watermark for a gateway file share.</p>
     * 
     * @param request ModifyGatewayFileShareWatermarkRequest
     * @return ModifyGatewayFileShareWatermarkResponse
     */
    public ModifyGatewayFileShareWatermarkResponse modifyGatewayFileShareWatermark(ModifyGatewayFileShareWatermarkRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyGatewayFileShareWatermarkWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the basic information of a specified gateway cluster, such as its name and description.</p>
     * 
     * @param request ModifyStorageBundleRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ModifyStorageBundleResponse
     */
    public ModifyStorageBundleResponse modifyStorageBundleWithOptions(ModifyStorageBundleRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.description)) {
            query.put("Description", request.description);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.storageBundleId)) {
            query.put("StorageBundleId", request.storageBundleId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ModifyStorageBundle"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ModifyStorageBundleResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Modifies the basic information of a specified gateway cluster, such as its name and description.</p>
     * 
     * @param request ModifyStorageBundleRequest
     * @return ModifyStorageBundleResponse
     */
    public ModifyStorageBundleResponse modifyStorageBundle(ModifyStorageBundleRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.modifyStorageBundleWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Activates the gateway service. The service must be activated before you can use the product.</p>
     * 
     * @param runtime runtime options for this request RuntimeOptions
     * @return OpenSgwServiceResponse
     */
    public OpenSgwServiceResponse openSgwServiceWithOptions(com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teaopenapi.models.OpenApiRequest req = new com.aliyun.teaopenapi.models.OpenApiRequest();
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OpenSgwService"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OpenSgwServiceResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Activates the gateway service. The service must be activated before you can use the product.</p>
     * @return OpenSgwServiceResponse
     */
    public OpenSgwServiceResponse openSgwService() throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.openSgwServiceWithOptions(runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>You can call the RemoveSharesFromExpressSync operation to delete multiple shares from an express synchronization group.</p>
     * 
     * @param request RemoveSharesFromExpressSyncRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveSharesFromExpressSyncResponse
     */
    public RemoveSharesFromExpressSyncResponse removeSharesFromExpressSyncWithOptions(RemoveSharesFromExpressSyncRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.expressSyncId)) {
            query.put("ExpressSyncId", request.expressSyncId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayShares)) {
            query.put("GatewayShares", request.gatewayShares);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveSharesFromExpressSync"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveSharesFromExpressSyncResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>You can call the RemoveSharesFromExpressSync operation to delete multiple shares from an express synchronization group.</p>
     * 
     * @param request RemoveSharesFromExpressSyncRequest
     * @return RemoveSharesFromExpressSyncResponse
     */
    public RemoveSharesFromExpressSyncResponse removeSharesFromExpressSync(RemoveSharesFromExpressSyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeSharesFromExpressSyncWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <blockquote>
     * <p>Warning: Restarting a file share causes temporary service interruptions. Proceed with caution.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Invokes RestartFileShares to restart file sharing on a Cloud Storage Gateway.</p>
     * 
     * @param request RestartFileSharesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RestartFileSharesResponse
     */
    public RestartFileSharesResponse restartFileSharesWithOptions(RestartFileSharesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.shareProtocol)) {
            query.put("ShareProtocol", request.shareProtocol);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RestartFileShares"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RestartFileSharesResponse());
    }

    /**
     * <b>description</b> :
     * <h3>Operation description</h3>
     * <blockquote>
     * <p>Warning: Restarting a file share causes temporary service interruptions. Proceed with caution.</p>
     * </blockquote>
     * 
     * <b>summary</b> : 
     * <p>Invokes RestartFileShares to restart file sharing on a Cloud Storage Gateway.</p>
     * 
     * @param request RestartFileSharesRequest
     * @return RestartFileSharesResponse
     */
    public RestartFileSharesResponse restartFileShares(RestartFileSharesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.restartFileSharesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>If you want to add an AD server, ensure that the AD server information is valid and the gateway can access the AD server using its DNS. You can call the SetGatewayDNS operation to set the DNS for the Cloud Storage Gateway.</li>
     * <li>If you add AD server information and information for another AD server already exists, the new information overwrites the existing information.</li>
     * <li>To purge the AD server information, set the IsEnabled parameter to false.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sets or purges the AD server information for a gateway.</p>
     * 
     * @param request SetGatewayADInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetGatewayADInfoResponse
     */
    public SetGatewayADInfoResponse setGatewayADInfoWithOptions(SetGatewayADInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isEnabled)) {
            query.put("IsEnabled", request.isEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.password)) {
            query.put("Password", request.password);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverIp)) {
            query.put("ServerIp", request.serverIp);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.username)) {
            query.put("Username", request.username);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetGatewayADInfo"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetGatewayADInfoResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>If you want to add an AD server, ensure that the AD server information is valid and the gateway can access the AD server using its DNS. You can call the SetGatewayDNS operation to set the DNS for the Cloud Storage Gateway.</li>
     * <li>If you add AD server information and information for another AD server already exists, the new information overwrites the existing information.</li>
     * <li>To purge the AD server information, set the IsEnabled parameter to false.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Sets or purges the AD server information for a gateway.</p>
     * 
     * @param request SetGatewayADInfoRequest
     * @return SetGatewayADInfoResponse
     */
    public SetGatewayADInfoResponse setGatewayADInfo(SetGatewayADInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setGatewayADInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>If the Cloud Storage Gateway has existing DNS server information, it is overwritten by the information that you specify.</li>
     * <li>Ensure that the DNS server information that you specify is valid.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds DNS server information to a file gateway.</p>
     * 
     * @param request SetGatewayDNSRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetGatewayDNSResponse
     */
    public SetGatewayDNSResponse setGatewayDNSWithOptions(SetGatewayDNSRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.dnsServer)) {
            query.put("DnsServer", request.dnsServer);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetGatewayDNS"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetGatewayDNSResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>If the Cloud Storage Gateway has existing DNS server information, it is overwritten by the information that you specify.</li>
     * <li>Ensure that the DNS server information that you specify is valid.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Adds DNS server information to a file gateway.</p>
     * 
     * @param request SetGatewayDNSRequest
     * @return SetGatewayDNSResponse
     */
    public SetGatewayDNSResponse setGatewayDNS(SetGatewayDNSRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setGatewayDNSWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Configures the SMB security level.</p>
     * 
     * @param request SetGatewaySMBSecurityStrategyRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return SetGatewaySMBSecurityStrategyResponse
     */
    public SetGatewaySMBSecurityStrategyResponse setGatewaySMBSecurityStrategyWithOptions(SetGatewaySMBSecurityStrategyRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityStrategy)) {
            query.put("SecurityStrategy", request.securityStrategy);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.smbEncryptStrategy)) {
            query.put("SmbEncryptStrategy", request.smbEncryptStrategy);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "SetGatewaySMBSecurityStrategy"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new SetGatewaySMBSecurityStrategyResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Configures the SMB security level.</p>
     * 
     * @param request SetGatewaySMBSecurityStrategyRequest
     * @return SetGatewaySMBSecurityStrategyResponse
     */
    public SetGatewaySMBSecurityStrategyResponse setGatewaySMBSecurityStrategy(SetGatewaySMBSecurityStrategyRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.setGatewaySMBSecurityStrategyWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>If you have a large number of instances, you can create multiple tags and add these tags to the instances. Then, you can query instances by tag.</p>
     * <ul>
     * <li>A tag consists of a key and a value. Each key must be unique in a region within an Alibaba Cloud account. Different keys can be mapped to the same value.</li>
     * <li>If you specify a tag that does not exist, the tag is automatically created and added to the specified gateway.</li>
     * <li>If the key of the tag that you want to add to a gateway is the same as the key of an existing tag that is added to the gateway, the tag that you want to add overwrites the existing tag.</li>
     * <li>You can attach up to 20 tags to each gateway.</li>
     * <li>You can attach tags to up to 50 gateways in an API request.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates tags and attaches the tags to resources.</p>
     * 
     * @param request TagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResourcesWithOptions(TagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceRegionId)) {
            query.put("ResourceRegionId", request.resourceRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tag)) {
            query.put("Tag", request.tag);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TagResources"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TagResourcesResponse());
    }

    /**
     * <b>description</b> :
     * <p>If you have a large number of instances, you can create multiple tags and add these tags to the instances. Then, you can query instances by tag.</p>
     * <ul>
     * <li>A tag consists of a key and a value. Each key must be unique in a region within an Alibaba Cloud account. Different keys can be mapped to the same value.</li>
     * <li>If you specify a tag that does not exist, the tag is automatically created and added to the specified gateway.</li>
     * <li>If the key of the tag that you want to add to a gateway is the same as the key of an existing tag that is added to the gateway, the tag that you want to add overwrites the existing tag.</li>
     * <li>You can attach up to 20 tags to each gateway.</li>
     * <li>You can attach tags to up to 50 gateways in an API request.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Creates tags and attaches the tags to resources.</p>
     * 
     * @param request TagResourcesRequest
     * @return TagResourcesResponse
     */
    public TagResourcesResponse tagResources(TagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.tagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Actively triggers a file gateway to perform a reverse synchronization on the specified path.</p>
     * 
     * @param request TriggerGatewayRemoteSyncRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return TriggerGatewayRemoteSyncResponse
     */
    public TriggerGatewayRemoteSyncResponse triggerGatewayRemoteSyncWithOptions(TriggerGatewayRemoteSyncRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.path)) {
            query.put("Path", request.path);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "TriggerGatewayRemoteSync"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new TriggerGatewayRemoteSyncResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Actively triggers a file gateway to perform a reverse synchronization on the specified path.</p>
     * 
     * @param request TriggerGatewayRemoteSyncRequest
     * @return TriggerGatewayRemoteSyncResponse
     */
    public TriggerGatewayRemoteSyncResponse triggerGatewayRemoteSync(TriggerGatewayRemoteSyncRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.triggerGatewayRemoteSyncWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>You can detach a maximum of 20 tags at a time.</li>
     * <li>After a tag is detached from an instance, the tag is automatically deleted if it is not attached to any other instances.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detaches tags from a specified gateway.</p>
     * 
     * @param request UntagResourcesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResourcesWithOptions(UntagResourcesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.all)) {
            query.put("All", request.all);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.regionId)) {
            query.put("RegionId", request.regionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceId)) {
            query.put("ResourceId", request.resourceId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceRegionId)) {
            query.put("ResourceRegionId", request.resourceRegionId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.resourceType)) {
            query.put("ResourceType", request.resourceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagKey)) {
            query.put("TagKey", request.tagKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UntagResources"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UntagResourcesResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following:</p>
     * <ul>
     * <li>You can detach a maximum of 20 tags at a time.</li>
     * <li>After a tag is detached from an instance, the tag is automatically deleted if it is not attached to any other instances.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Detaches tags from a specified gateway.</p>
     * 
     * @param request UntagResourcesRequest
     * @return UntagResourcesResponse
     */
    public UntagResourcesResponse untagResources(UntagResourcesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.untagResourcesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You have created and deployed an iSCSI gateway and configured a block volume.</li>
     * <li>This operation updates all exposed parameters of the block volume. If you do not want to update a specific parameter, you must specify its initial value in the request. Otherwise, the parameter is reset to its default value.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the configuration of a block volume on an iSCSI gateway.</p>
     * 
     * @param request UpdateGatewayBlockVolumeRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayBlockVolumeResponse
     */
    public UpdateGatewayBlockVolumeResponse updateGatewayBlockVolumeWithOptions(UpdateGatewayBlockVolumeRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.chapEnabled)) {
            query.put("ChapEnabled", request.chapEnabled);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chapInPassword)) {
            query.put("ChapInPassword", request.chapInPassword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.chapInUser)) {
            query.put("ChapInUser", request.chapInUser);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.size)) {
            query.put("Size", request.size);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGatewayBlockVolume"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayBlockVolumeResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You have created and deployed an iSCSI gateway and configured a block volume.</li>
     * <li>This operation updates all exposed parameters of the block volume. If you do not want to update a specific parameter, you must specify its initial value in the request. Otherwise, the parameter is reset to its default value.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates the configuration of a block volume on an iSCSI gateway.</p>
     * 
     * @param request UpdateGatewayBlockVolumeRequest
     * @return UpdateGatewayBlockVolumeResponse
     */
    public UpdateGatewayBlockVolumeResponse updateGatewayBlockVolume(UpdateGatewayBlockVolumeRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateGatewayBlockVolumeWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You have created and deployed a file gateway, and configured a file share.</li>
     * <li>This operation updates all exposed parameters of the specified file share. If you do not want to change the value of a specific parameter, set it to its current value. Otherwise, it is reset to its default value.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>This operation updates the configuration of a file share for a file gateway.</p>
     * 
     * @param request UpdateGatewayFileShareRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpdateGatewayFileShareResponse
     */
    public UpdateGatewayFileShareResponse updateGatewayFileShareWithOptions(UpdateGatewayFileShareRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accessBasedEnumeration)) {
            query.put("AccessBasedEnumeration", request.accessBasedEnumeration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.backendLimit)) {
            query.put("BackendLimit", request.backendLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.browsable)) {
            query.put("Browsable", request.browsable);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.bypassCacheRead)) {
            query.put("BypassCacheRead", request.bypassCacheRead);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cacheMode)) {
            query.put("CacheMode", request.cacheMode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientSideCmk)) {
            query.put("ClientSideCmk", request.clientSideCmk);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientSideEncryption)) {
            query.put("ClientSideEncryption", request.clientSideEncryption);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.directIO)) {
            query.put("DirectIO", request.directIO);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.downloadLimit)) {
            query.put("DownloadLimit", request.downloadLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.fastReclaim)) {
            query.put("FastReclaim", request.fastReclaim);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.frontendLimit)) {
            query.put("FrontendLimit", request.frontendLimit);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ignoreDelete)) {
            query.put("IgnoreDelete", request.ignoreDelete);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.inPlace)) {
            query.put("InPlace", request.inPlace);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.indexId)) {
            query.put("IndexId", request.indexId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.kmsRotatePeriod)) {
            query.put("KmsRotatePeriod", request.kmsRotatePeriod);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.lagPeriod)) {
            query.put("LagPeriod", request.lagPeriod);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.name)) {
            query.put("Name", request.name);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nfsV4Optimization)) {
            query.put("NfsV4Optimization", request.nfsV4Optimization);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pollingInterval)) {
            query.put("PollingInterval", request.pollingInterval);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readOnlyClientList)) {
            query.put("ReadOnlyClientList", request.readOnlyClientList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readOnlyUserList)) {
            query.put("ReadOnlyUserList", request.readOnlyUserList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readWriteClientList)) {
            query.put("ReadWriteClientList", request.readWriteClientList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.readWriteUserList)) {
            query.put("ReadWriteUserList", request.readWriteUserList);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remoteSync)) {
            query.put("RemoteSync", request.remoteSync);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.remoteSyncDownload)) {
            query.put("RemoteSyncDownload", request.remoteSyncDownload);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverSideAlgorithm)) {
            query.put("ServerSideAlgorithm", request.serverSideAlgorithm);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverSideCmk)) {
            query.put("ServerSideCmk", request.serverSideCmk);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.serverSideEncryption)) {
            query.put("ServerSideEncryption", request.serverSideEncryption);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.squash)) {
            query.put("Squash", request.squash);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.transferAcceleration)) {
            query.put("TransferAcceleration", request.transferAcceleration);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.windowsAcl)) {
            query.put("WindowsAcl", request.windowsAcl);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpdateGatewayFileShare"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpdateGatewayFileShareResponse());
    }

    /**
     * <b>description</b> :
     * <p>Before you call this operation, note the following:</p>
     * <ul>
     * <li>You have created and deployed a file gateway, and configured a file share.</li>
     * <li>This operation updates all exposed parameters of the specified file share. If you do not want to change the value of a specific parameter, set it to its current value. Otherwise, it is reset to its default value.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>This operation updates the configuration of a file share for a file gateway.</p>
     * 
     * @param request UpdateGatewayFileShareRequest
     * @return UpdateGatewayFileShareResponse
     */
    public UpdateGatewayFileShareResponse updateGatewayFileShare(UpdateGatewayFileShareRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.updateGatewayFileShareWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>You can update a gateway that is only in the Running or Activated state.</li>
     * <li>During the update process, the gateway cannot respond to other requests.
     * **
     * <strong>Warning</strong> Updating gateways will cause temporary business interruptions. Exercise caution when performing this operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates a gateway.</p>
     * 
     * @param request UpgradeGatewayRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UpgradeGatewayResponse
     */
    public UpgradeGatewayResponse upgradeGatewayWithOptions(UpgradeGatewayRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UpgradeGateway"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UpgradeGatewayResponse());
    }

    /**
     * <b>description</b> :
     * <h3><a href="#"></a>Usage notes</h3>
     * <p>When you call this operation, take note of the following items:</p>
     * <ul>
     * <li>You can update a gateway that is only in the Running or Activated state.</li>
     * <li>During the update process, the gateway cannot respond to other requests.
     * **
     * <strong>Warning</strong> Updating gateways will cause temporary business interruptions. Exercise caution when performing this operation.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Updates a gateway.</p>
     * 
     * @param request UpgradeGatewayRequest
     * @return UpgradeGatewayResponse
     */
    public UpgradeGatewayResponse upgradeGateway(UpgradeGatewayRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.upgradeGatewayWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>You can call this operation only when the gateway is in the Running or Activated state.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Uploads gateway support information.</p>
     * 
     * @param request UploadGatewayLogRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UploadGatewayLogResponse
     */
    public UploadGatewayLogResponse uploadGatewayLogWithOptions(UploadGatewayLogRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.gatewayId)) {
            query.put("GatewayId", request.gatewayId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.securityToken)) {
            query.put("SecurityToken", request.securityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UploadGatewayLog"),
            new TeaPair("version", "2018-05-11"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UploadGatewayLogResponse());
    }

    /**
     * <b>description</b> :
     * <p>When you call this operation, note the following items:</p>
     * <ul>
     * <li>You can call this operation only when the gateway is in the Running or Activated state.</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>Uploads gateway support information.</p>
     * 
     * @param request UploadGatewayLogRequest
     * @return UploadGatewayLogResponse
     */
    public UploadGatewayLogResponse uploadGatewayLog(UploadGatewayLogRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.uploadGatewayLogWithOptions(request, runtime);
    }
}
