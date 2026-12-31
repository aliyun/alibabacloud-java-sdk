// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.push20261118;

import com.aliyun.tea.*;
import com.aliyun.push20261118.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        final String __userAgentInitialEndpoint = super._endpoint;
        this._productId = "Push";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("ap-northeast-1", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-northeast-2-pop", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-south-1", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-southeast-1", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-southeast-2", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-southeast-3", "cloudpush.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-pop", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing-gov-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-beijing-nu16-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-chengdu", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-edge-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-fujian", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-haidian-cm12-c01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-bj-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-finance", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-prod-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-2", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-3", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hangzhou-test-306", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hongkong", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-hongkong-finance-pop", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-north-2-gov-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-qingdao", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-qingdao-nebula", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-et15-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-et2-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-finance-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-inner", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shanghai-internal-test-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen-inner", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen-st4-d01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-shenzhen-su18-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-wuhan", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-yushanfang", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-zhangbei-na61-b01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou-na62-a01", "cloudpush.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-nebula-1", "cloudpush.aliyuncs.com"),
            new TeaPair("eu-central-1", "cloudpush.aliyuncs.com"),
            new TeaPair("eu-west-1", "cloudpush.aliyuncs.com"),
            new TeaPair("eu-west-1-oxs", "cloudpush.aliyuncs.com"),
            new TeaPair("me-east-1", "cloudpush.aliyuncs.com"),
            new TeaPair("rus-west-1-pop", "cloudpush.aliyuncs.com"),
            new TeaPair("us-east-1", "cloudpush.aliyuncs.com"),
            new TeaPair("us-west-1", "cloudpush.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("push", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
        super._endpoint = this._endpoint;
        try {
            java.lang.Object __uaAttributes = com.aliyun.teaopenapi.Client.class.getField("_attributeMap").get(this);
            if (__uaAttributes != null) {
                @SuppressWarnings("unchecked")
                java.util.Map<String, String> __uaMetadata = (java.util.Map<String, String>) __uaAttributes.getClass().getField("key").get(__uaAttributes);
                if (__uaMetadata != null) {
                    __uaMetadata.put("productVersion", __getProductVersion());
                    if (super._endpoint == null || super._endpoint.isEmpty()) {
                        __uaMetadata.put("endpointSource", "u");
                    } else if (!java.util.Objects.equals(super._endpoint, __userAgentInitialEndpoint)) {
                        __uaMetadata.put("endpointSource", "l");
                    } else {
                        __uaMetadata.put("endpointSource", "p");
                    }
                }
            }
        } catch (java.lang.ReflectiveOperationException | java.lang.RuntimeException | java.lang.LinkageError __uaUnavailable) {
            // Optional UA metadata must not prevent construction with an older core.
        }
    }

    private static String __getProductVersion() {
        try (java.io.InputStream input = Client.class.getResourceAsStream("sdk-ua/Client.properties")) {
            if (input != null) {
                java.util.Properties properties = new java.util.Properties();
                properties.load(input);
                String version = properties.getProperty("sdk.project.version");
                if (version != null && version.matches("[0-9][A-Za-z0-9._+-]{0,127}")) {
                    return version;
                }
            }
        } catch (java.io.IOException | java.lang.RuntimeException ignored) {
            // Missing or malformed optional metadata must not break the request.
        }
        return "u";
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
     * <p>将指定标签（Tag）绑定到目标设备，便于后续在 <code>PushV2</code> 中按标签条件圈选人群发送推送。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>（按设备维度绑定）；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>单次请求 <code>ClientKey</code> 最多传入 <strong>1,000</strong> 个设备 ID，<code>TagName</code> 最多传入 <strong>100</strong> 个标签（单个标签长度不超过 128 个字符）。</li>
     * <li>单个设备最多绑定 <strong>128</strong> 个标签，单个应用最多创建 <strong>10,000</strong> 个活跃标签；重复绑定相同标签时系统自动幂等去重。</li>
     * <li>若目标标签刚通过 <code>RemoveTag</code> 发起删除且仍处于异步清理冷却期，重新绑定该同名标签将返回 <code>TagInDeleting</code>（HTTP 405）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>绑定标签</p>
     * 
     * @param request BindTagRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return BindTagResponse
     */
    public BindTagResponse bindTagWithOptions(BindTagRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientKey)) {
            query.put("ClientKey", request.clientKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyType)) {
            query.put("KeyType", request.keyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagName)) {
            query.put("TagName", request.tagName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "BindTag"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new BindTagResponse());
    }

    /**
     * <b>description</b> :
     * <p>将指定标签（Tag）绑定到目标设备，便于后续在 <code>PushV2</code> 中按标签条件圈选人群发送推送。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>（按设备维度绑定）；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>单次请求 <code>ClientKey</code> 最多传入 <strong>1,000</strong> 个设备 ID，<code>TagName</code> 最多传入 <strong>100</strong> 个标签（单个标签长度不超过 128 个字符）。</li>
     * <li>单个设备最多绑定 <strong>128</strong> 个标签，单个应用最多创建 <strong>10,000</strong> 个活跃标签；重复绑定相同标签时系统自动幂等去重。</li>
     * <li>若目标标签刚通过 <code>RemoveTag</code> 发起删除且仍处于异步清理冷却期，重新绑定该同名标签将返回 <code>TagInDeleting</code>（HTTP 405）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>绑定标签</p>
     * 
     * @param request BindTagRequest
     * @return BindTagResponse
     */
    public BindTagResponse bindTag(BindTagRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.bindTagWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>用于取消通过 <code>PushV2</code> 或 <code>MassPushV2</code> 创建且尚未开始下发的定时推送任务（<code>SCHEDULED</code>），也可用于终止进行中的持续推送任务（<code>CONTINUOUS_OPEN</code>）。</p>
     * <ul>
     * <li>本接口适用于国际地域（<code>Version=2026-11-18</code>，仅支持 HTTPS），需传入与创建任务时一致的 <code>AppKey</code> 与 <code>MessageId</code>。</li>
     * <li>仅当任务处于可取消状态时操作生效，并同步释放关联配额预留；若任务已开始下发、已完成或已取消，接口将返回 <code>TaskNotCancellable</code>（HTTP 409）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>取消定时推送任务</p>
     * 
     * @param request CancelPushRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CancelPushResponse
     */
    public CancelPushResponse cancelPushWithOptions(CancelPushRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messageId)) {
            query.put("MessageId", request.messageId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CancelPush"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CancelPushResponse());
    }

    /**
     * <b>description</b> :
     * <p>用于取消通过 <code>PushV2</code> 或 <code>MassPushV2</code> 创建且尚未开始下发的定时推送任务（<code>SCHEDULED</code>），也可用于终止进行中的持续推送任务（<code>CONTINUOUS_OPEN</code>）。</p>
     * <ul>
     * <li>本接口适用于国际地域（<code>Version=2026-11-18</code>，仅支持 HTTPS），需传入与创建任务时一致的 <code>AppKey</code> 与 <code>MessageId</code>。</li>
     * <li>仅当任务处于可取消状态时操作生效，并同步释放关联配额预留；若任务已开始下发、已完成或已取消，接口将返回 <code>TaskNotCancellable</code>（HTTP 409）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>取消定时推送任务</p>
     * 
     * @param request CancelPushRequest
     * @return CancelPushResponse
     */
    public CancelPushResponse cancelPush(CancelPushRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.cancelPushWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）在国际地域的 Android 厂商通道与 iOS APNs 凭据配置及有效期状态。</p>
     * <ul>
     * <li><strong>国际地域 <code>Status</code> 枚举说明</strong>：<code>ProductionCertInfo.Status</code> 与 <code>DevelopmentCertInfo.Status</code> 返回 <code>ACTIVE</code>（生效中）、<code>EXPIRED</code>（已过期）、<code>INACTIVE</code>（未启用）或 <code>UNCONFIGURED</code>（未配置），请勿仅按 <code>ExipreTime</code> 大小判断证书是否可用。</li>
     * <li>当使用 APNs P8 鉴权密钥或未配置证书时，<code>ExipreTime</code> 返回 <code>0</code>；使用 P12 证书时返回 Unix 毫秒级时间戳（单位：ms）。</li>
     * <li><code>Android</code> 字段仅反映国际地域支持的厂商通道（FCM、华为、荣耀、OPPO）是否已配置可用凭据。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>检查应用推送证书配置状态</p>
     * 
     * @param request CheckCertificateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckCertificateResponse
     */
    public CheckCertificateResponse checkCertificateWithOptions(CheckCertificateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckCertificate"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckCertificateResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）在国际地域的 Android 厂商通道与 iOS APNs 凭据配置及有效期状态。</p>
     * <ul>
     * <li><strong>国际地域 <code>Status</code> 枚举说明</strong>：<code>ProductionCertInfo.Status</code> 与 <code>DevelopmentCertInfo.Status</code> 返回 <code>ACTIVE</code>（生效中）、<code>EXPIRED</code>（已过期）、<code>INACTIVE</code>（未启用）或 <code>UNCONFIGURED</code>（未配置），请勿仅按 <code>ExipreTime</code> 大小判断证书是否可用。</li>
     * <li>当使用 APNs P8 鉴权密钥或未配置证书时，<code>ExipreTime</code> 返回 <code>0</code>；使用 P12 证书时返回 Unix 毫秒级时间戳（单位：ms）。</li>
     * <li><code>Android</code> 字段仅反映国际地域支持的厂商通道（FCM、华为、荣耀、OPPO）是否已配置可用凭据。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>检查应用推送证书配置状态</p>
     * 
     * @param request CheckCertificateRequest
     * @return CheckCertificateResponse
     */
    public CheckCertificateResponse checkCertificate(CheckCertificateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkCertificateWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>用于批量检查指定设备 ID 列表在当前应用（<code>AppKey</code>）中的注册与可用状态，便于业务侧排查无效或未注册设备。</p>
     * <ul>
     * <li>单次请求 <code>DeviceIds</code> 以英文逗号分隔，最多支持校验 <strong>1,000</strong> 个设备 ID。</li>
     * <li>仅校验当前地域（<code>ap-southeast-1</code>）该应用下的 Android 与 iOS 设备注册记录。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>批量检查设备有效性</p>
     * 
     * @param request CheckDevicesRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CheckDevicesResponse
     */
    public CheckDevicesResponse checkDevicesWithOptions(CheckDevicesRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceIds)) {
            query.put("DeviceIds", request.deviceIds);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CheckDevices"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CheckDevicesResponse());
    }

    /**
     * <b>description</b> :
     * <p>用于批量检查指定设备 ID 列表在当前应用（<code>AppKey</code>）中的注册与可用状态，便于业务侧排查无效或未注册设备。</p>
     * <ul>
     * <li>单次请求 <code>DeviceIds</code> 以英文逗号分隔，最多支持校验 <strong>1,000</strong> 个设备 ID。</li>
     * <li>仅校验当前地域（<code>ap-southeast-1</code>）该应用下的 Android 与 iOS 设备注册记录。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>批量检查设备有效性</p>
     * 
     * @param request CheckDevicesRequest
     * @return CheckDevicesResponse
     */
    public CheckDevicesResponse checkDevices(CheckDevicesRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.checkDevicesWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）下已创建的全部活跃标签名称列表。</p>
     * <ul>
     * <li>国际地域（<code>2026-11-18</code>）默认最多返回 <strong>10,000</strong> 条标签记录，按标签名称字典序排列。</li>
     * <li>返回结果会自动过滤已调用 <code>RemoveTag</code> 处于异步删除中（<code>DELETING</code>）的标签以及系统内部保留标签。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询应用标签列表</p>
     * 
     * @param request ListTagsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return ListTagsResponse
     */
    public ListTagsResponse listTagsWithOptions(ListTagsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "ListTags"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new ListTagsResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）下已创建的全部活跃标签名称列表。</p>
     * <ul>
     * <li>国际地域（<code>2026-11-18</code>）默认最多返回 <strong>10,000</strong> 条标签记录，按标签名称字典序排列。</li>
     * <li>返回结果会自动过滤已调用 <code>RemoveTag</code> 处于异步删除中（<code>DELETING</code>）的标签以及系统内部保留标签。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询应用标签列表</p>
     * 
     * @param request ListTagsRequest
     * @return ListTagsResponse
     */
    public ListTagsResponse listTags(ListTagsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.listTagsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>请确保在使用该接口前，已充分了解 EMAS 移动推送产品的<a href="https://help.aliyun.com/document_detail/434638.html">收费方式和价格</a>。</em>*
     * 在短时间内需要向大量不同设备或账号分别发送差异化内容的业务场景下，直接循环单推容易触发 QPS 限流。本接口支持单次最多传入 <strong>100</strong> 个独立的 <code>PushTask</code> 推送任务，按顺序返回对应的 <code>MessageIds</code> 列表。</p>
     * <ul>
     * <li>本接口适用于国际地域（新加坡 <code>ap-southeast-1</code>，API 版本 <code>2026-11-18</code>，仅支持 HTTPS），继承 <code>PushV2</code> 的全部国际地域能力与通道约束。</li>
     * <li><code>PushTasks</code> 中每条任务的 <code>Action</code> 仅支持 <code>PUSH_IMMEDIATELY</code>（立即推送）与 <code>SCHEDULED_PUSH</code>（定时推送）。</li>
     * <li>每条任务的 <code>Target.Type</code> 仅支持 <code>DEVICE</code> 与 <code>ACCOUNT</code>（国际地域默认关闭 <code>ALIAS</code>，不支持 <code>TAG</code>/<code>ALL</code>/<code>FILE</code> 及短信补发 <code>Options.Sms</code>）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>新版批量推送接口</p>
     * 
     * @param tmpReq MassPushV2Request
     * @param runtime runtime options for this request RuntimeOptions
     * @return MassPushV2Response
     */
    public MassPushV2Response massPushV2WithOptions(MassPushV2Request tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        MassPushV2ShrinkRequest request = new MassPushV2ShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.pushTasks)) {
            request.pushTasksShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.pushTasks, "PushTasks", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.idempotentToken)) {
            query.put("IdempotentToken", request.idempotentToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pushTasksShrink)) {
            query.put("PushTasks", request.pushTasksShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "MassPushV2"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new MassPushV2Response());
    }

    /**
     * <b>description</b> :
     * <p><em>请确保在使用该接口前，已充分了解 EMAS 移动推送产品的<a href="https://help.aliyun.com/document_detail/434638.html">收费方式和价格</a>。</em>*
     * 在短时间内需要向大量不同设备或账号分别发送差异化内容的业务场景下，直接循环单推容易触发 QPS 限流。本接口支持单次最多传入 <strong>100</strong> 个独立的 <code>PushTask</code> 推送任务，按顺序返回对应的 <code>MessageIds</code> 列表。</p>
     * <ul>
     * <li>本接口适用于国际地域（新加坡 <code>ap-southeast-1</code>，API 版本 <code>2026-11-18</code>，仅支持 HTTPS），继承 <code>PushV2</code> 的全部国际地域能力与通道约束。</li>
     * <li><code>PushTasks</code> 中每条任务的 <code>Action</code> 仅支持 <code>PUSH_IMMEDIATELY</code>（立即推送）与 <code>SCHEDULED_PUSH</code>（定时推送）。</li>
     * <li>每条任务的 <code>Target.Type</code> 仅支持 <code>DEVICE</code> 与 <code>ACCOUNT</code>（国际地域默认关闭 <code>ALIAS</code>，不支持 <code>TAG</code>/<code>ALL</code>/<code>FILE</code> 及短信补发 <code>Options.Sms</code>）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>新版批量推送接口</p>
     * 
     * @param request MassPushV2Request
     * @return MassPushV2Response
     */
    public MassPushV2Response massPushV2(MassPushV2Request request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.massPushV2WithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p><em>请确保在使用该接口前，已充分了解 EMAS 移动推送产品的<a href="https://help.aliyun.com/document_detail/434638.html">收费方式和价格</a>。</em>*
     * 本接口适用于国际地域（新加坡 <code>ap-southeast-1</code>，API 版本 <code>2026-11-18</code>，接入点 <code>emaspush.ap-southeast-1.aliyuncs.com</code>，仅支持 HTTPS 协议），支持 <strong>Android</strong> 与 <strong>iOS</strong> 平台推送（暂不支持 HarmonyOS）。</p>
     * <ul>
     * <li>应用按创建时所属地域严格隔离，调用时需传入归属于当前地域的 <code>AppKey</code>，跨地域调用将返回 <code>AppRegionMismatch</code>。</li>
     * <li>Android 厂商通道支持 FCM、华为、荣耀与 OPPO（暂不支持小米、vivo、魅族及 Android ACCS 通道）；iOS 支持 APNs（P8/P12）与自有长连（ELS）。</li>
     * <li>国际地域暂不支持短信补发（<code>Options.Sms</code>）、别名推送（<code>Target.Type=ALIAS</code>）及纯 <code>NOT</code> 标签表达式，传入将返回 <code>RegionUnsupported</code> 或参数校验错误。</li>
     * <li>纯 FCM 透传消息载荷（<code>Title</code> + <code>Body</code> JSON）上限为 2,800 字节；全量/标签广播任务默认间隔 1 秒流控，超限返回 <code>Throttling.User</code>。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>新版高级推送接口</p>
     * 
     * @param tmpReq PushV2Request
     * @param runtime runtime options for this request RuntimeOptions
     * @return PushV2Response
     */
    public PushV2Response pushV2WithOptions(PushV2Request tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        PushV2ShrinkRequest request = new PushV2ShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.pushTask)) {
            request.pushTaskShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.pushTask, "PushTask", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.idempotentToken)) {
            query.put("IdempotentToken", request.idempotentToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pushTaskShrink)) {
            query.put("PushTask", request.pushTaskShrink);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "PushV2"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new PushV2Response());
    }

    /**
     * <b>description</b> :
     * <p><em>请确保在使用该接口前，已充分了解 EMAS 移动推送产品的<a href="https://help.aliyun.com/document_detail/434638.html">收费方式和价格</a>。</em>*
     * 本接口适用于国际地域（新加坡 <code>ap-southeast-1</code>，API 版本 <code>2026-11-18</code>，接入点 <code>emaspush.ap-southeast-1.aliyuncs.com</code>，仅支持 HTTPS 协议），支持 <strong>Android</strong> 与 <strong>iOS</strong> 平台推送（暂不支持 HarmonyOS）。</p>
     * <ul>
     * <li>应用按创建时所属地域严格隔离，调用时需传入归属于当前地域的 <code>AppKey</code>，跨地域调用将返回 <code>AppRegionMismatch</code>。</li>
     * <li>Android 厂商通道支持 FCM、华为、荣耀与 OPPO（暂不支持小米、vivo、魅族及 Android ACCS 通道）；iOS 支持 APNs（P8/P12）与自有长连（ELS）。</li>
     * <li>国际地域暂不支持短信补发（<code>Options.Sms</code>）、别名推送（<code>Target.Type=ALIAS</code>）及纯 <code>NOT</code> 标签表达式，传入将返回 <code>RegionUnsupported</code> 或参数校验错误。</li>
     * <li>纯 FCM 透传消息载荷（<code>Title</code> + <code>Body</code> JSON）上限为 2,800 字节；全量/标签广播任务默认间隔 1 秒流控，超限返回 <code>Throttling.User</code>。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>新版高级推送接口</p>
     * 
     * @param request PushV2Request
     * @return PushV2Response
     */
    public PushV2Response pushV2(PushV2Request request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.pushV2WithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询单个已注册设备在当前应用（<code>AppKey</code>）下的详细信息，包括平台类型、推送开关、长连接在线态、绑定账号、标签及最近活跃时间。</p>
     * <ul>
     * <li><code>DeviceType</code> 返回全大写平台标识（<code>ANDROID</code> 或 <code>IOS</code>），国际地域不包含 HarmonyOS 设备。</li>
     * <li><code>DeviceToken</code> 返回当前主活跃通道地址并强制进行安全脱敏展示。</li>
     * <li>国际地域暂不支持手机号绑定与别名（Alias）能力，<code>PhoneNumber</code> 与 <code>Alias</code> 默认返回空字符串；<code>LastOnlineTime</code> 采用 ISO 8601 UTC 格式。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询设备详情</p>
     * 
     * @param request QueryDeviceInfoRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryDeviceInfoResponse
     */
    public QueryDeviceInfoResponse queryDeviceInfoWithOptions(QueryDeviceInfoRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceId)) {
            query.put("DeviceId", request.deviceId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryDeviceInfo"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryDeviceInfoResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询单个已注册设备在当前应用（<code>AppKey</code>）下的详细信息，包括平台类型、推送开关、长连接在线态、绑定账号、标签及最近活跃时间。</p>
     * <ul>
     * <li><code>DeviceType</code> 返回全大写平台标识（<code>ANDROID</code> 或 <code>IOS</code>），国际地域不包含 HarmonyOS 设备。</li>
     * <li><code>DeviceToken</code> 返回当前主活跃通道地址并强制进行安全脱敏展示。</li>
     * <li>国际地域暂不支持手机号绑定与别名（Alias）能力，<code>PhoneNumber</code> 与 <code>Alias</code> 默认返回空字符串；<code>LastOnlineTime</code> 采用 ISO 8601 UTC 格式。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询设备详情</p>
     * 
     * @param request QueryDeviceInfoRequest
     * @return QueryDeviceInfoResponse
     */
    public QueryDeviceInfoResponse queryDeviceInfo(QueryDeviceInfoRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryDeviceInfoWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询应用维度的每日新增设备数（<code>NEW</code>）或累计设备总数（<code>TOTAL</code>）统计数据。</p>
     * <ul>
     * <li><strong>统计时区与周期限制</strong>：国际地域统一按 <strong>UTC（零时区）</strong> 切日，仅支持按天返回；<code>StartTime</code> 与 <code>EndTime</code> 均采用 ISO 8601 UTC 格式（<code>YYYY-MM-DDThh:mm:ssZ</code>），查询跨度最长不超过 <strong>31 天</strong>，且 <code>StartTime</code> 不可晚于 <code>EndTime</code> 或当前时间。</li>
     * <li><code>DeviceType</code> 支持 <code>ALL</code>、<code>ANDROID</code>、<code>iOS</code>（国际地域不包含 HarmonyOS 数据），不传默认 <code>ALL</code>。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>设备新增与留存</p>
     * 
     * @param request QueryDeviceStatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryDeviceStatResponse
     */
    public QueryDeviceStatResponse queryDeviceStatWithOptions(QueryDeviceStatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.deviceType)) {
            query.put("DeviceType", request.deviceType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.queryType)) {
            query.put("QueryType", request.queryType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryDeviceStat"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryDeviceStatResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询应用维度的每日新增设备数（<code>NEW</code>）或累计设备总数（<code>TOTAL</code>）统计数据。</p>
     * <ul>
     * <li><strong>统计时区与周期限制</strong>：国际地域统一按 <strong>UTC（零时区）</strong> 切日，仅支持按天返回；<code>StartTime</code> 与 <code>EndTime</code> 均采用 ISO 8601 UTC 格式（<code>YYYY-MM-DDThh:mm:ssZ</code>），查询跨度最长不超过 <strong>31 天</strong>，且 <code>StartTime</code> 不可晚于 <code>EndTime</code> 或当前时间。</li>
     * <li><code>DeviceType</code> 支持 <code>ALL</code>、<code>ANDROID</code>、<code>iOS</code>（国际地域不包含 HarmonyOS 数据），不传默认 <code>ALL</code>。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>设备新增与留存</p>
     * 
     * @param request QueryDeviceStatRequest
     * @return QueryDeviceStatResponse
     */
    public QueryDeviceStatResponse queryDeviceStat(QueryDeviceStatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryDeviceStatWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询指定业务账号（<code>Account</code>）在当前应用（<code>AppKey</code>）下已绑定的全部有效设备 ID 列表。</p>
     * <ul>
     * <li><code>Account</code> 参数按 UTF-8 编码强校验，最大长度不超过 <strong>64 字节</strong>。</li>
     * <li>查询直接回查当前地域设备主表，返回结果按 <code>DeviceId</code> 升序排列。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>按账号查询绑定设备列表</p>
     * 
     * @param request QueryDevicesByAccountRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryDevicesByAccountResponse
     */
    public QueryDevicesByAccountResponse queryDevicesByAccountWithOptions(QueryDevicesByAccountRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.account)) {
            query.put("Account", request.account);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryDevicesByAccount"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryDevicesByAccountResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询指定业务账号（<code>Account</code>）在当前应用（<code>AppKey</code>）下已绑定的全部有效设备 ID 列表。</p>
     * <ul>
     * <li><code>Account</code> 参数按 UTF-8 编码强校验，最大长度不超过 <strong>64 字节</strong>。</li>
     * <li>查询直接回查当前地域设备主表，返回结果按 <code>DeviceId</code> 升序排列。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>按账号查询绑定设备列表</p>
     * 
     * @param request QueryDevicesByAccountRequest
     * @return QueryDevicesByAccountResponse
     */
    public QueryDevicesByAccountResponse queryDevicesByAccount(QueryDevicesByAccountRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryDevicesByAccountWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>分页查询指定应用（<code>AppKey</code>）的历史推送任务记录，支持按消息类型、目标类型、触发来源与标题/正文关键字组合筛选。</p>
     * <ul>
     * <li><code>StartTime</code> 与 <code>EndTime</code> 为必填项，时间跨度不超过 <strong>31 天</strong>，底层记录默认保留约 <strong>30 天</strong>；所有返回时间字段（<code>PushTime</code>）均采用 ISO 8601 UTC 格式。</li>
     * <li>建议使用 <code>PageSize</code>（1~100，默认 20）配合 <code>NextToken</code> 游标翻页（兼容传统 <code>Page</code> 页码翻页）。</li>
     * <li>国际地域不包含 HarmonyOS 及 <code>ALIAS</code> 类型的历史推送记录。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询推送记录列表</p>
     * 
     * @param request QueryPushRecordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryPushRecordsResponse
     */
    public QueryPushRecordsResponse queryPushRecordsWithOptions(QueryPushRecordsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyword)) {
            query.put("Keyword", request.keyword);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maxResults)) {
            query.put("MaxResults", request.maxResults);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.nextToken)) {
            query.put("NextToken", request.nextToken);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.page)) {
            query.put("Page", request.page);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pushType)) {
            query.put("PushType", request.pushType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.source)) {
            query.put("Source", request.source);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.target)) {
            query.put("Target", request.target);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryPushRecords"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryPushRecordsResponse());
    }

    /**
     * <b>description</b> :
     * <p>分页查询指定应用（<code>AppKey</code>）的历史推送任务记录，支持按消息类型、目标类型、触发来源与标题/正文关键字组合筛选。</p>
     * <ul>
     * <li><code>StartTime</code> 与 <code>EndTime</code> 为必填项，时间跨度不超过 <strong>31 天</strong>，底层记录默认保留约 <strong>30 天</strong>；所有返回时间字段（<code>PushTime</code>）均采用 ISO 8601 UTC 格式。</li>
     * <li>建议使用 <code>PageSize</code>（1~100，默认 20）配合 <code>NextToken</code> 游标翻页（兼容传统 <code>Page</code> 页码翻页）。</li>
     * <li>国际地域不包含 HarmonyOS 及 <code>ALIAS</code> 类型的历史推送记录。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询推送记录列表</p>
     * 
     * @param request QueryPushRecordsRequest
     * @return QueryPushRecordsResponse
     */
    public QueryPushRecordsResponse queryPushRecords(QueryPushRecordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryPushRecordsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）按天聚合的推送全链路统计数据（受理数、送出数、到达数、打开数、清除数）。</p>
     * <ul>
     * <li><strong>国际地域说明</strong>：<code>Granularity</code> 当前仅支持 <code>DAY</code>（按天统计，T+1 生效），统一按 <strong>UTC（零时区）</strong> 切日；查询跨度不超过 <strong>31 天</strong>。</li>
     * <li>国际地域暂不支持短信补发功能，返回结果中的 5 个 <code>Sms*</code> 短信统计字段恒为空值（<code>null</code>）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询应用维度推送统计</p>
     * 
     * @param request QueryPushStatByAppRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryPushStatByAppResponse
     */
    public QueryPushStatByAppResponse queryPushStatByAppWithOptions(QueryPushStatByAppRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularity)) {
            query.put("Granularity", request.granularity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryPushStatByApp"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryPushStatByAppResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询指定应用（<code>AppKey</code>）按天聚合的推送全链路统计数据（受理数、送出数、到达数、打开数、清除数）。</p>
     * <ul>
     * <li><strong>国际地域说明</strong>：<code>Granularity</code> 当前仅支持 <code>DAY</code>（按天统计，T+1 生效），统一按 <strong>UTC（零时区）</strong> 切日；查询跨度不超过 <strong>31 天</strong>。</li>
     * <li>国际地域暂不支持短信补发功能，返回结果中的 5 个 <code>Sms*</code> 短信统计字段恒为空值（<code>null</code>）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询应用维度推送统计</p>
     * 
     * @param request QueryPushStatByAppRequest
     * @return QueryPushStatByAppResponse
     */
    public QueryPushStatByAppResponse queryPushStatByApp(QueryPushStatByAppRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryPushStatByAppWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询单条推送消息（<code>MessageId</code>）在全生命周期各阶段的汇总统计计数。</p>
     * <ul>
     * <li><strong>数据窗口说明</strong>：默认返回 T+1 离线权威统计数据，保留窗口为近 <strong>14 天</strong>（UTC 今日前 14 天至昨日）；当日新发送尚未完成 T+1 汇总前可能返回空列表。</li>
     * <li>国际地域暂不支持短信补发，返回结果中的 5 个 <code>Sms*</code> 字段恒为空值（<code>null</code>）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询消息级推送与回执统计</p>
     * 
     * @param request QueryPushStatByMsgRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryPushStatByMsgResponse
     */
    public QueryPushStatByMsgResponse queryPushStatByMsgWithOptions(QueryPushStatByMsgRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.messageId)) {
            query.put("MessageId", request.messageId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryPushStatByMsg"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryPushStatByMsgResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询单条推送消息（<code>MessageId</code>）在全生命周期各阶段的汇总统计计数。</p>
     * <ul>
     * <li><strong>数据窗口说明</strong>：默认返回 T+1 离线权威统计数据，保留窗口为近 <strong>14 天</strong>（UTC 今日前 14 天至昨日）；当日新发送尚未完成 T+1 汇总前可能返回空列表。</li>
     * <li>国际地域暂不支持短信补发，返回结果中的 5 个 <code>Sms*</code> 字段恒为空值（<code>null</code>）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询消息级推送与回执统计</p>
     * 
     * @param request QueryPushStatByMsgRequest
     * @return QueryPushStatByMsgResponse
     */
    public QueryPushStatByMsgResponse queryPushStatByMsg(QueryPushStatByMsgRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryPushStatByMsgWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询单个设备在当前移动推送应用下已绑定的标签列表，自动过滤正在删除中的标签。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>每次查询仅支持传入单个设备 ID（<code>ClientKey</code>）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询对象已绑标签</p>
     * 
     * @param request QueryTagsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryTagsResponse
     */
    public QueryTagsResponse queryTagsWithOptions(QueryTagsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientKey)) {
            query.put("ClientKey", request.clientKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyType)) {
            query.put("KeyType", request.keyType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryTags"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryTagsResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询单个设备在当前移动推送应用下已绑定的标签列表，自动过滤正在删除中的标签。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>每次查询仅支持传入单个设备 ID（<code>ClientKey</code>）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>查询对象已绑标签</p>
     * 
     * @param request QueryTagsRequest
     * @return QueryTagsResponse
     */
    public QueryTagsResponse queryTags(QueryTagsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryTagsWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>查询应用维度的去重活跃设备统计数据（T+1 预计算口径，用于账单与活跃规模核对）。</p>
     * <ul>
     * <li><strong>统计时区与周期限制</strong>：国际地域统一按 <strong>UTC（零时区）</strong> 切日；按 <code>DAY</code> 查询时间跨度不超过 <strong>31 天</strong>，按 <code>MONTH</code> 查询跨度不超过 <strong>366 天</strong>（超限分别返回 <code>InvalidPeriod.ExceedMonth</code> / <code>InvalidPeriod.ExceedYear</code>）。</li>
     * <li><code>Granularity</code> 区分大小写，仅支持 <code>DAY</code> 或 <code>MONTH</code>，传入其他值返回 <code>Invalid.Parameter</code>（HTTP 400）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>去重设备统计</p>
     * 
     * @param request QueryUniqueDeviceStatRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return QueryUniqueDeviceStatResponse
     */
    public QueryUniqueDeviceStatResponse queryUniqueDeviceStatWithOptions(QueryUniqueDeviceStatRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.endTime)) {
            query.put("EndTime", request.endTime);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.granularity)) {
            query.put("Granularity", request.granularity);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.startTime)) {
            query.put("StartTime", request.startTime);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "QueryUniqueDeviceStat"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new QueryUniqueDeviceStatResponse());
    }

    /**
     * <b>description</b> :
     * <p>查询应用维度的去重活跃设备统计数据（T+1 预计算口径，用于账单与活跃规模核对）。</p>
     * <ul>
     * <li><strong>统计时区与周期限制</strong>：国际地域统一按 <strong>UTC（零时区）</strong> 切日；按 <code>DAY</code> 查询时间跨度不超过 <strong>31 天</strong>，按 <code>MONTH</code> 查询跨度不超过 <strong>366 天</strong>（超限分别返回 <code>InvalidPeriod.ExceedMonth</code> / <code>InvalidPeriod.ExceedYear</code>）。</li>
     * <li><code>Granularity</code> 区分大小写，仅支持 <code>DAY</code> 或 <code>MONTH</code>，传入其他值返回 <code>Invalid.Parameter</code>（HTTP 400）。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>去重设备统计</p>
     * 
     * @param request QueryUniqueDeviceStatRequest
     * @return QueryUniqueDeviceStatResponse
     */
    public QueryUniqueDeviceStatResponse queryUniqueDeviceStat(QueryUniqueDeviceStatRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.queryUniqueDeviceStatWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>删除当前应用（<code>AppKey</code>）下的指定标签名称。</p>
     * <ul>
     * <li>调用成功后标签会立即标记为删除中（<code>DELETING</code>），后台将异步清理所有设备的该标签绑定关系，耗时取决于该标签绑定的设备规模。</li>
     * <li><strong>删除冷却期提示</strong>：在后台异步清理完成前，请勿重新绑定或重建同名标签；冷却期内调用 <code>BindTag</code> 绑定同名标签将返回 <code>TagInDeleting</code>（HTTP 405）。建议同一应用删除并重建同名标签至少间隔 5 分钟以上。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>删除应用标签</p>
     * 
     * @param request RemoveTagRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return RemoveTagResponse
     */
    public RemoveTagResponse removeTagWithOptions(RemoveTagRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagName)) {
            query.put("TagName", request.tagName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "RemoveTag"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new RemoveTagResponse());
    }

    /**
     * <b>description</b> :
     * <p>删除当前应用（<code>AppKey</code>）下的指定标签名称。</p>
     * <ul>
     * <li>调用成功后标签会立即标记为删除中（<code>DELETING</code>），后台将异步清理所有设备的该标签绑定关系，耗时取决于该标签绑定的设备规模。</li>
     * <li><strong>删除冷却期提示</strong>：在后台异步清理完成前，请勿重新绑定或重建同名标签；冷却期内调用 <code>BindTag</code> 绑定同名标签将返回 <code>TagInDeleting</code>（HTTP 405）。建议同一应用删除并重建同名标签至少间隔 5 分钟以上。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>删除应用标签</p>
     * 
     * @param request RemoveTagRequest
     * @return RemoveTagResponse
     */
    public RemoveTagResponse removeTag(RemoveTagRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.removeTagWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>用于解除一个或多个设备与指定标签的绑定关系，解绑后设备不再命中该标签的后续推送。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>单次请求 <code>ClientKey</code> 最多支持 <strong>1,000</strong> 个设备 ID，<code>TagName</code> 最多支持 <strong>100</strong> 个标签，单个标签长度不超过 128 个字符。</li>
     * <li>解绑操作仅移除设备与标签的关联关系，不会删除应用维度的标签定义；如需彻底删除标签请调用 <code>RemoveTag</code>。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>解绑标签</p>
     * 
     * @param request UnbindTagRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return UnbindTagResponse
     */
    public UnbindTagResponse unbindTagWithOptions(UnbindTagRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.appKey)) {
            query.put("AppKey", request.appKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.clientKey)) {
            query.put("ClientKey", request.clientKey);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.keyType)) {
            query.put("KeyType", request.keyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.tagName)) {
            query.put("TagName", request.tagName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "UnbindTag"),
            new TeaPair("version", "2026-11-18"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new UnbindTagResponse());
    }

    /**
     * <b>description</b> :
     * <p>用于解除一个或多个设备与指定标签的绑定关系，解绑后设备不再命中该标签的后续推送。</p>
     * <ul>
     * <li><strong>国际地域重要约束</strong>：<code>KeyType</code> 当前<strong>仅支持 <code>DEVICE</code></strong>；传入 <code>ACCOUNT</code> 将返回 <code>InvalidKeyType.Format</code>，传入 <code>ALIAS</code> 将返回 <code>RegionUnsupported</code>。</li>
     * <li>单次请求 <code>ClientKey</code> 最多支持 <strong>1,000</strong> 个设备 ID，<code>TagName</code> 最多支持 <strong>100</strong> 个标签，单个标签长度不超过 128 个字符。</li>
     * <li>解绑操作仅移除设备与标签的关联关系，不会删除应用维度的标签定义；如需彻底删除标签请调用 <code>RemoveTag</code>。</li>
     * </ul>
     * 
     * <b>summary</b> : 
     * <p>解绑标签</p>
     * 
     * @param request UnbindTagRequest
     * @return UnbindTagResponse
     */
    public UnbindTagResponse unbindTag(UnbindTagRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.unbindTagWithOptions(request, runtime);
    }
}
