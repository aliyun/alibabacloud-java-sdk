// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227;

import com.aliyun.tea.*;
import com.aliyun.agency20250227.models.*;

public class Client extends com.aliyun.teaopenapi.Client {

    public Client(com.aliyun.teaopenapi.models.Config config) throws Exception {
        super(config);
        this._productId = "Agency";
        com.aliyun.gateway.pop.Client gatewayClient = new com.aliyun.gateway.pop.Client();
        this._spi = gatewayClient;
        this._endpointRule = "regional";
        this._endpointMap = TeaConverter.buildMap(
            new TeaPair("ap-northeast-1", "agency.aliyuncs.com"),
            new TeaPair("ap-northeast-2-pop", "agency.aliyuncs.com"),
            new TeaPair("ap-south-1", "agency.aliyuncs.com"),
            new TeaPair("ap-southeast-2", "agency.aliyuncs.com"),
            new TeaPair("ap-southeast-3", "agency.aliyuncs.com"),
            new TeaPair("ap-southeast-5", "agency.aliyuncs.com"),
            new TeaPair("cn-beijing", "agency.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-1", "agency.aliyuncs.com"),
            new TeaPair("cn-beijing-finance-pop", "agency.aliyuncs.com"),
            new TeaPair("cn-beijing-gov-1", "agency.aliyuncs.com"),
            new TeaPair("cn-beijing-nu16-b01", "agency.aliyuncs.com"),
            new TeaPair("cn-chengdu", "agency.aliyuncs.com"),
            new TeaPair("cn-edge-1", "agency.aliyuncs.com"),
            new TeaPair("cn-fujian", "agency.aliyuncs.com"),
            new TeaPair("cn-haidian-cm12-c01", "agency.aliyuncs.com"),
            new TeaPair("cn-hangzhou", "agency.aliyuncs.com"),
            new TeaPair("cn-hangzhou-bj-b01", "agency.aliyuncs.com"),
            new TeaPair("cn-hangzhou-finance", "agency.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-prod-1", "agency.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-1", "agency.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-2", "agency.aliyuncs.com"),
            new TeaPair("cn-hangzhou-internal-test-3", "agency.aliyuncs.com"),
            new TeaPair("cn-hangzhou-test-306", "agency.aliyuncs.com"),
            new TeaPair("cn-hongkong", "agency.aliyuncs.com"),
            new TeaPair("cn-hongkong-finance-pop", "agency.aliyuncs.com"),
            new TeaPair("cn-huhehaote", "agency.aliyuncs.com"),
            new TeaPair("cn-huhehaote-nebula-1", "agency.aliyuncs.com"),
            new TeaPair("cn-north-2-gov-1", "agency.aliyuncs.com"),
            new TeaPair("cn-qingdao", "agency.aliyuncs.com"),
            new TeaPair("cn-qingdao-nebula", "agency.aliyuncs.com"),
            new TeaPair("cn-shanghai", "agency.aliyuncs.com"),
            new TeaPair("cn-shanghai-et15-b01", "agency.aliyuncs.com"),
            new TeaPair("cn-shanghai-et2-b01", "agency.aliyuncs.com"),
            new TeaPair("cn-shanghai-finance-1", "agency.aliyuncs.com"),
            new TeaPair("cn-shanghai-inner", "agency.aliyuncs.com"),
            new TeaPair("cn-shanghai-internal-test-1", "agency.aliyuncs.com"),
            new TeaPair("cn-shenzhen", "agency.aliyuncs.com"),
            new TeaPair("cn-shenzhen-finance-1", "agency.aliyuncs.com"),
            new TeaPair("cn-shenzhen-inner", "agency.aliyuncs.com"),
            new TeaPair("cn-shenzhen-st4-d01", "agency.aliyuncs.com"),
            new TeaPair("cn-shenzhen-su18-b01", "agency.aliyuncs.com"),
            new TeaPair("cn-wuhan", "agency.aliyuncs.com"),
            new TeaPair("cn-wulanchabu", "agency.aliyuncs.com"),
            new TeaPair("cn-yushanfang", "agency.aliyuncs.com"),
            new TeaPair("cn-zhangbei", "agency.aliyuncs.com"),
            new TeaPair("cn-zhangbei-na61-b01", "agency.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou", "agency.aliyuncs.com"),
            new TeaPair("cn-zhangjiakou-na62-a01", "agency.aliyuncs.com"),
            new TeaPair("cn-zhengzhou-nebula-1", "agency.aliyuncs.com"),
            new TeaPair("eu-central-1", "agency.aliyuncs.com"),
            new TeaPair("eu-west-1", "agency.aliyuncs.com"),
            new TeaPair("eu-west-1-oxs", "agency.aliyuncs.com"),
            new TeaPair("me-east-1", "agency.aliyuncs.com"),
            new TeaPair("rus-west-1-pop", "agency.aliyuncs.com"),
            new TeaPair("us-east-1", "agency.aliyuncs.com"),
            new TeaPair("us-west-1", "agency.aliyuncs.com")
        );
        this.checkConfig(config);
        this._endpoint = this.getEndpoint("agency", _regionId, _endpointRule, _network, _suffix, _endpointMap, _endpoint);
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
     * <p>Creates a customer note.</p>
     * 
     * @param request CustomerNoteCreateRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CustomerNoteCreateResponse
     */
    public CustomerNoteCreateResponse customerNoteCreateWithOptions(CustomerNoteCreateRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactInformation)) {
            body.put("ContactInformation", request.contactInformation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contactName)) {
            body.put("ContactName", request.contactName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerName)) {
            body.put("CustomerName", request.customerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerUid)) {
            body.put("CustomerUid", request.customerUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.noteContent)) {
            body.put("NoteContent", request.noteContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.touchDate)) {
            body.put("TouchDate", request.touchDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CustomerNoteCreate"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CustomerNoteCreateResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Creates a customer note.</p>
     * 
     * @param request CustomerNoteCreateRequest
     * @return CustomerNoteCreateResponse
     */
    public CustomerNoteCreateResponse customerNoteCreate(CustomerNoteCreateRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.customerNoteCreateWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a customer note.</p>
     * 
     * @param request CustomerNoteEditRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CustomerNoteEditResponse
     */
    public CustomerNoteEditResponse customerNoteEditWithOptions(CustomerNoteEditRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.contactInformation)) {
            body.put("ContactInformation", request.contactInformation);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.contactName)) {
            body.put("ContactName", request.contactName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.noteContent)) {
            body.put("NoteContent", request.noteContent);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.noteId)) {
            body.put("NoteId", request.noteId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.touchDate)) {
            body.put("TouchDate", request.touchDate);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CustomerNoteEdit"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CustomerNoteEditResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Updates a customer note.</p>
     * 
     * @param request CustomerNoteEditRequest
     * @return CustomerNoteEditResponse
     */
    public CustomerNoteEditResponse customerNoteEdit(CustomerNoteEditRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.customerNoteEditWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of customer notes by using paging.</p>
     * 
     * @param request CustomerNoteListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CustomerNoteListResponse
     */
    public CustomerNoteListResponse customerNoteListWithOptions(CustomerNoteListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customerUid)) {
            body.put("CustomerUid", request.customerUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            body.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CustomerNoteList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CustomerNoteListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of customer notes by using paging.</p>
     * 
     * @param request CustomerNoteListRequest
     * @return CustomerNoteListResponse
     */
    public CustomerNoteListResponse customerNoteList(CustomerNoteListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.customerNoteListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a customer note.</p>
     * 
     * @param request CustomerNoteListDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return CustomerNoteListDetailResponse
     */
    public CustomerNoteListDetailResponse customerNoteListDetailWithOptions(CustomerNoteListDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.noteId)) {
            body.put("NoteId", request.noteId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "CustomerNoteListDetail"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new CustomerNoteListDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a customer note.</p>
     * 
     * @param request CustomerNoteListDetailRequest
     * @return CustomerNoteListDetailResponse
     */
    public CustomerNoteListDetailResponse customerNoteListDetail(CustomerNoteListDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.customerNoteListDetailWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>You must call this operation by using an Alibaba Cloud account (Alibaba Cloud UID).</li>
     * <li>The caller must be a valid ecosystem distribution partner.</li>
     * <li>If you call this operation multiple times for the same billing cycle within the minimum interval (8 hours by default), the system returns the previously generated file and does not export it again.</li>
     * <li>If a generated file is matched for a historical billing cycle (3 months by default), the system reuses the file and does not export it again.</li>
     * <li>Billing cycle range: Only billing cycles within a specific number of recent months (12 months by default) are supported.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the bill export file for a specific billing cycle of a domestic partner and pushes the file to the OSS bucket specified by the partner.</p>
     * 
     * @param request GetBillDetailFileListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetBillDetailFileListResponse
     */
    public GetBillDetailFileListResponse getBillDetailFileListWithOptions(GetBillDetailFileListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billMonth)) {
            query.put("BillMonth", request.billMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossAccessKeyId)) {
            query.put("OssAccessKeyId", request.ossAccessKeyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossAccessKeySecret)) {
            query.put("OssAccessKeySecret", request.ossAccessKeySecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketName)) {
            query.put("OssBucketName", request.ossBucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossEndpoint)) {
            query.put("OssEndpoint", request.ossEndpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossRegion)) {
            query.put("OssRegion", request.ossRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossSecurityToken)) {
            query.put("OssSecurityToken", request.ossSecurityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetBillDetailFileList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetBillDetailFileListResponse());
    }

    /**
     * <b>description</b> :
     * <ol>
     * <li>You must call this operation by using an Alibaba Cloud account (Alibaba Cloud UID).</li>
     * <li>The caller must be a valid ecosystem distribution partner.</li>
     * <li>If you call this operation multiple times for the same billing cycle within the minimum interval (8 hours by default), the system returns the previously generated file and does not export it again.</li>
     * <li>If a generated file is matched for a historical billing cycle (3 months by default), the system reuses the file and does not export it again.</li>
     * <li>Billing cycle range: Only billing cycles within a specific number of recent months (12 months by default) are supported.</li>
     * </ol>
     * 
     * <b>summary</b> : 
     * <p>Queries the bill export file for a specific billing cycle of a domestic partner and pushes the file to the OSS bucket specified by the partner.</p>
     * 
     * @param request GetBillDetailFileListRequest
     * @return GetBillDetailFileListResponse
     */
    public GetBillDetailFileListResponse getBillDetailFileList(GetBillDetailFileListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getBillDetailFileListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the commission details of a partner.</p>
     * 
     * @param request GetCommissionDetailFileListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCommissionDetailFileListResponse
     */
    public GetCommissionDetailFileListResponse getCommissionDetailFileListWithOptions(GetCommissionDetailFileListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billMonth)) {
            query.put("BillMonth", request.billMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossAccessKeyId)) {
            query.put("OssAccessKeyId", request.ossAccessKeyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossAccessKeySecret)) {
            query.put("OssAccessKeySecret", request.ossAccessKeySecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketName)) {
            query.put("OssBucketName", request.ossBucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossEndpoint)) {
            query.put("OssEndpoint", request.ossEndpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossRegion)) {
            query.put("OssRegion", request.ossRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossSecurityToken)) {
            query.put("OssSecurityToken", request.ossSecurityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCommissionDetailFileList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCommissionDetailFileListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the commission details of a partner.</p>
     * 
     * @param request GetCommissionDetailFileListRequest
     * @return GetCommissionDetailFileListResponse
     */
    public GetCommissionDetailFileListResponse getCommissionDetailFileList(GetCommissionDetailFileListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCommissionDetailFileListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic details of a customer (basic information block).</p>
     * 
     * @param request GetCustomerBasicDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCustomerBasicDetailResponse
     */
    public GetCustomerBasicDetailResponse getCustomerBasicDetailWithOptions(GetCustomerBasicDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessRelationType)) {
            query.put("BusinessRelationType", request.businessRelationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerPk)) {
            query.put("CustomerPk", request.customerPk);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCustomerBasicDetail"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCustomerBasicDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the basic details of a customer (basic information block).</p>
     * 
     * @param request GetCustomerBasicDetailRequest
     * @return GetCustomerBasicDetailResponse
     */
    public GetCustomerBasicDetailResponse getCustomerBasicDetail(GetCustomerBasicDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCustomerBasicDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the customer invitations for a registration record.</p>
     * 
     * @param request GetCustomerInvitationListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCustomerInvitationListResponse
     */
    public GetCustomerInvitationListResponse getCustomerInvitationListWithOptions(GetCustomerInvitationListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.recordId)) {
            query.put("RecordId", request.recordId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCustomerInvitationList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCustomerInvitationListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the customer invitations for a registration record.</p>
     * 
     * @param request GetCustomerInvitationListRequest
     * @return GetCustomerInvitationListResponse
     */
    public GetCustomerInvitationListResponse getCustomerInvitationList(GetCustomerInvitationListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCustomerInvitationListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve the customers associated with a partner.</p>
     * 
     * @param tmpReq GetCustomerListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCustomerListResponse
     */
    public GetCustomerListResponse getCustomerListWithOptions(GetCustomerListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetCustomerListShrinkRequest request = new GetCustomerListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.globalConsumptionTag)) {
            request.globalConsumptionTagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.globalConsumptionTag, "GlobalConsumptionTag", "json");
        }

        if (!com.aliyun.teautil.Common.isUnset(tmpReq.maasConsumptionTag)) {
            request.maasConsumptionTagShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.maasConsumptionTag, "MaasConsumptionTag", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.businessRelationType)) {
            query.put("BusinessRelationType", request.businessRelationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cashBalanceMax)) {
            query.put("CashBalanceMax", request.cashBalanceMax);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cashBalanceMin)) {
            query.put("CashBalanceMin", request.cashBalanceMin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerAccount)) {
            query.put("CustomerAccount", request.customerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerClassification)) {
            query.put("CustomerClassification", request.customerClassification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerPk)) {
            query.put("CustomerPk", request.customerPk);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerRebateType)) {
            query.put("CustomerRebateType", request.customerRebateType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.globalConsumptionTagShrink)) {
            query.put("GlobalConsumptionTag", request.globalConsumptionTagShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.isNewCustomer)) {
            query.put("IsNewCustomer", request.isNewCustomer);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maasConsumptionTagShrink)) {
            query.put("MaasConsumptionTag", request.maasConsumptionTagShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.maasLibraryType)) {
            query.put("MaasLibraryType", request.maasLibraryType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paymentNotificationStatus)) {
            query.put("PaymentNotificationStatus", request.paymentNotificationStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pendingInvoiceAmountMax)) {
            query.put("PendingInvoiceAmountMax", request.pendingInvoiceAmountMax);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pendingInvoiceAmountMin)) {
            query.put("PendingInvoiceAmountMin", request.pendingInvoiceAmountMin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.planReleaseDateEnd)) {
            query.put("PlanReleaseDateEnd", request.planReleaseDateEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.planReleaseDateStart)) {
            query.put("PlanReleaseDateStart", request.planReleaseDateStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.planReleaseReason)) {
            query.put("PlanReleaseReason", request.planReleaseReason);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.realName)) {
            query.put("RealName", request.realName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportType)) {
            query.put("ReportType", request.reportType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCustomerList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCustomerListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve the customers associated with a partner.</p>
     * 
     * @param request GetCustomerListRequest
     * @return GetCustomerListResponse
     */
    public GetCustomerListResponse getCustomerList(GetCustomerListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCustomerListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries partner customer acquisition orders.</p>
     * 
     * @param tmpReq GetCustomerOrderListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCustomerOrderListResponse
     */
    public GetCustomerOrderListResponse getCustomerOrderListWithOptions(GetCustomerOrderListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetCustomerOrderListShrinkRequest request = new GetCustomerOrderListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.orderTypeList)) {
            request.orderTypeListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.orderTypeList, "OrderTypeList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customerAccount)) {
            query.put("CustomerAccount", request.customerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerUid)) {
            query.put("CustomerUid", request.customerUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderCreateAfter)) {
            query.put("OrderCreateAfter", request.orderCreateAfter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderCreateBefore)) {
            query.put("OrderCreateBefore", request.orderCreateBefore);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderId)) {
            query.put("OrderId", request.orderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderPayAfter)) {
            query.put("OrderPayAfter", request.orderPayAfter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderPayBefore)) {
            query.put("OrderPayBefore", request.orderPayBefore);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderStatus)) {
            query.put("OrderStatus", request.orderStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderTypeListShrink)) {
            query.put("OrderTypeList", request.orderTypeListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payAmountAfter)) {
            query.put("PayAmountAfter", request.payAmountAfter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payAmountBefore)) {
            query.put("PayAmountBefore", request.payAmountBefore);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payType)) {
            query.put("PayType", request.payType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productName)) {
            query.put("ProductName", request.productName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ramAccountForCustomerManager)) {
            query.put("RamAccountForCustomerManager", request.ramAccountForCustomerManager);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.rebateType)) {
            query.put("RebateType", request.rebateType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCustomerOrderList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCustomerOrderListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries partner customer acquisition orders.</p>
     * 
     * @param request GetCustomerOrderListRequest
     * @return GetCustomerOrderListResponse
     */
    public GetCustomerOrderListResponse getCustomerOrderList(GetCustomerOrderListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCustomerOrderListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of customer registration records by using paging.</p>
     * 
     * @param request GetCustomerReportListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetCustomerReportListResponse
     */
    public GetCustomerReportListResponse getCustomerReportListWithOptions(GetCustomerReportListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.applyType)) {
            query.put("ApplyType", request.applyType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessRelationType)) {
            query.put("BusinessRelationType", request.businessRelationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerAccount)) {
            query.put("CustomerAccount", request.customerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerPk)) {
            query.put("CustomerPk", request.customerPk);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportInvalidTimeEnd)) {
            query.put("ReportInvalidTimeEnd", request.reportInvalidTimeEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportInvalidTimeStart)) {
            query.put("ReportInvalidTimeStart", request.reportInvalidTimeStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportName)) {
            query.put("ReportName", request.reportName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportStatus)) {
            query.put("ReportStatus", request.reportStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportTimeEnd)) {
            query.put("ReportTimeEnd", request.reportTimeEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportTimeStart)) {
            query.put("ReportTimeStart", request.reportTimeStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sceneType)) {
            query.put("SceneType", request.sceneType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.submittedByAccount)) {
            query.put("SubmittedByAccount", request.submittedByAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.submittedByName)) {
            query.put("SubmittedByName", request.submittedByName);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetCustomerReportList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetCustomerReportListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries a list of customer registration records by using paging.</p>
     * 
     * @param request GetCustomerReportListRequest
     * @return GetCustomerReportListResponse
     */
    public GetCustomerReportListResponse getCustomerReportList(GetCustomerReportListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getCustomerReportListWithOptions(request, runtime);
    }

    /**
     * <b>description</b> :
     * <p>Ensure that the current caller account is a T1 distribution partner. 
     * <notice>Available only on the international site.</notice></p>
     * 
     * <b>summary</b> : 
     * <p>Downloads the commission details of international partners.</p>
     * 
     * @param request GetIntlCommissionDetailFileListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetIntlCommissionDetailFileListResponse
     */
    public GetIntlCommissionDetailFileListResponse getIntlCommissionDetailFileListWithOptions(GetIntlCommissionDetailFileListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.billMonth)) {
            query.put("BillMonth", request.billMonth);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossAccessKeyId)) {
            query.put("OssAccessKeyId", request.ossAccessKeyId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossAccessKeySecret)) {
            query.put("OssAccessKeySecret", request.ossAccessKeySecret);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossBucketName)) {
            query.put("OssBucketName", request.ossBucketName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossEndpoint)) {
            query.put("OssEndpoint", request.ossEndpoint);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossRegion)) {
            query.put("OssRegion", request.ossRegion);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.ossSecurityToken)) {
            query.put("OssSecurityToken", request.ossSecurityToken);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetIntlCommissionDetailFileList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetIntlCommissionDetailFileListResponse());
    }

    /**
     * <b>description</b> :
     * <p>Ensure that the current caller account is a T1 distribution partner. 
     * <notice>Available only on the international site.</notice></p>
     * 
     * <b>summary</b> : 
     * <p>Downloads the commission details of international partners.</p>
     * 
     * @param request GetIntlCommissionDetailFileListRequest
     * @return GetIntlCommissionDetailFileListResponse
     */
    public GetIntlCommissionDetailFileListResponse getIntlCommissionDetailFileList(GetIntlCommissionDetailFileListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getIntlCommissionDetailFileListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve the list of released customers for a partner.</p>
     * 
     * @param request GetReleasedCustomerListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetReleasedCustomerListResponse
     */
    public GetReleasedCustomerListResponse getReleasedCustomerListWithOptions(GetReleasedCustomerListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.actualReleaseDateEnd)) {
            query.put("ActualReleaseDateEnd", request.actualReleaseDateEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.actualReleaseDateStart)) {
            query.put("ActualReleaseDateStart", request.actualReleaseDateStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.actualReleaseReason)) {
            query.put("ActualReleaseReason", request.actualReleaseReason);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessRelationType)) {
            query.put("BusinessRelationType", request.businessRelationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cashBalanceMax)) {
            query.put("CashBalanceMax", request.cashBalanceMax);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.cashBalanceMin)) {
            query.put("CashBalanceMin", request.cashBalanceMin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerAccount)) {
            query.put("CustomerAccount", request.customerAccount);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerClassification)) {
            query.put("CustomerClassification", request.customerClassification);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerPk)) {
            query.put("CustomerPk", request.customerPk);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerRebateType)) {
            query.put("CustomerRebateType", request.customerRebateType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.paymentNotificationStatus)) {
            query.put("PaymentNotificationStatus", request.paymentNotificationStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pendingInvoiceAmountMax)) {
            query.put("PendingInvoiceAmountMax", request.pendingInvoiceAmountMax);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pendingInvoiceAmountMin)) {
            query.put("PendingInvoiceAmountMin", request.pendingInvoiceAmountMin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.realName)) {
            query.put("RealName", request.realName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.reportType)) {
            query.put("ReportType", request.reportType);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetReleasedCustomerList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetReleasedCustomerListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query to retrieve the list of released customers for a partner.</p>
     * 
     * @param request GetReleasedCustomerListRequest
     * @return GetReleasedCustomerListResponse
     */
    public GetReleasedCustomerListResponse getReleasedCustomerList(GetReleasedCustomerListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getReleasedCustomerListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the partner renewal rate.</p>
     * 
     * @param request GetRenewalRateListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetRenewalRateListResponse
     */
    public GetRenewalRateListResponse getRenewalRateListWithOptions(GetRenewalRateListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.fiscalYearAndQuarter)) {
            query.put("FiscalYearAndQuarter", request.fiscalYearAndQuarter);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetRenewalRateList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetRenewalRateListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the partner renewal rate.</p>
     * 
     * @param request GetRenewalRateListRequest
     * @return GetRenewalRateListResponse
     */
    public GetRenewalRateListResponse getRenewalRateList(GetRenewalRateListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getRenewalRateListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of secondary distributors.</p>
     * 
     * @param request GetSubPartnerListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSubPartnerListResponse
     */
    public GetSubPartnerListResponse getSubPartnerListWithOptions(GetSubPartnerListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subPartnerCompanyName)) {
            query.put("SubPartnerCompanyName", request.subPartnerCompanyName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subPartnerPid)) {
            query.put("SubPartnerPid", request.subPartnerPid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSubPartnerList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSubPartnerListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the list of secondary distributors.</p>
     * 
     * @param request GetSubPartnerListRequest
     * @return GetSubPartnerListResponse
     */
    public GetSubPartnerListResponse getSubPartnerList(GetSubPartnerListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSubPartnerListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries channel expansion orders.</p>
     * 
     * @param tmpReq GetSubPartnerOrderListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return GetSubPartnerOrderListResponse
     */
    public GetSubPartnerOrderListResponse getSubPartnerOrderListWithOptions(GetSubPartnerOrderListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        GetSubPartnerOrderListShrinkRequest request = new GetSubPartnerOrderListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.orderTypeList)) {
            request.orderTypeListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.orderTypeList, "OrderTypeList", "json");
        }

        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.orderCreateAfter)) {
            query.put("OrderCreateAfter", request.orderCreateAfter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderCreateBefore)) {
            query.put("OrderCreateBefore", request.orderCreateBefore);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderId)) {
            query.put("OrderId", request.orderId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderPayAfter)) {
            query.put("OrderPayAfter", request.orderPayAfter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderPayBefore)) {
            query.put("OrderPayBefore", request.orderPayBefore);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderStatus)) {
            query.put("OrderStatus", request.orderStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderTypeListShrink)) {
            query.put("OrderTypeList", request.orderTypeListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            query.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payAmountAfter)) {
            query.put("PayAmountAfter", request.payAmountAfter);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payAmountBefore)) {
            query.put("PayAmountBefore", request.payAmountBefore);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.payType)) {
            query.put("PayType", request.payType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productCode)) {
            query.put("ProductCode", request.productCode);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.productName)) {
            query.put("ProductName", request.productName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.projectId)) {
            query.put("ProjectId", request.projectId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subPartnerName)) {
            query.put("SubPartnerName", request.subPartnerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.subPartnerUid)) {
            query.put("SubPartnerUid", request.subPartnerUid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "GetSubPartnerOrderList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new GetSubPartnerOrderListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries channel expansion orders.</p>
     * 
     * @param request GetSubPartnerOrderListRequest
     * @return GetSubPartnerOrderListResponse
     */
    public GetSubPartnerOrderListResponse getSubPartnerOrderList(GetSubPartnerOrderListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.getSubPartnerOrderListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an intelligence group by group ID. The group ID is grouped by customer UID and can be queried from the intelligence list API.</p>
     * 
     * @param request IntelligenceDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return IntelligenceDetailResponse
     */
    public IntelligenceDetailResponse intelligenceDetailWithOptions(IntelligenceDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "IntelligenceDetail"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new IntelligenceDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of an intelligence group by group ID. The group ID is grouped by customer UID and can be queried from the intelligence list API.</p>
     * 
     * @param request IntelligenceDetailRequest
     * @return IntelligenceDetailResponse
     */
    public IntelligenceDetailResponse intelligenceDetail(IntelligenceDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.intelligenceDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits batch feedback for intelligence groups.</p>
     * 
     * @param request IntelligenceFeedbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return IntelligenceFeedbackResponse
     */
    public IntelligenceFeedbackResponse intelligenceFeedbackWithOptions(IntelligenceFeedbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.feedbackInfo)) {
            body.put("FeedbackInfo", request.feedbackInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.feedbackJson)) {
            body.put("FeedbackJson", request.feedbackJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.opportunityId)) {
            body.put("OpportunityId", request.opportunityId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.opportunityName)) {
            body.put("OpportunityName", request.opportunityName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.targetStatus)) {
            body.put("TargetStatus", request.targetStatus);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "IntelligenceFeedback"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new IntelligenceFeedbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits batch feedback for intelligence groups.</p>
     * 
     * @param request IntelligenceFeedbackRequest
     * @return IntelligenceFeedbackResponse
     */
    public IntelligenceFeedbackResponse intelligenceFeedback(IntelligenceFeedbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.intelligenceFeedbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the intelligence records grouped by customer.</p>
     * 
     * @param tmpReq IntelligenceListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return IntelligenceListResponse
     */
    public IntelligenceListResponse intelligenceListWithOptions(IntelligenceListRequest tmpReq, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(tmpReq);
        IntelligenceListShrinkRequest request = new IntelligenceListShrinkRequest();
        com.aliyun.openapiutil.Client.convert(tmpReq, request);
        if (!com.aliyun.teautil.Common.isUnset(tmpReq.intelligenceStatusList)) {
            request.intelligenceStatusListShrink = com.aliyun.openapiutil.Client.arrayToStringWithSpecifiedStyle(tmpReq.intelligenceStatusList, "IntelligenceStatusList", "json");
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.accountName)) {
            body.put("AccountName", request.accountName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessRelationType)) {
            body.put("BusinessRelationType", request.businessRelationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerName)) {
            body.put("CustomerName", request.customerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.employeeAccountName)) {
            body.put("EmployeeAccountName", request.employeeAccountName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.followDaysMax)) {
            body.put("FollowDaysMax", request.followDaysMax);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.followDaysMin)) {
            body.put("FollowDaysMin", request.followDaysMin);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gmtCreateEnd)) {
            body.put("GmtCreateEnd", request.gmtCreateEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gmtCreateStart)) {
            body.put("GmtCreateStart", request.gmtCreateStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.intelligenceName)) {
            body.put("IntelligenceName", request.intelligenceName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.intelligenceStatusListShrink)) {
            body.put("IntelligenceStatusList", request.intelligenceStatusListShrink);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderDirection)) {
            body.put("OrderDirection", request.orderDirection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderField)) {
            body.put("OrderField", request.orderField);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            body.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "IntelligenceList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new IntelligenceListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the intelligence records grouped by customer.</p>
     * 
     * @param request IntelligenceListRequest
     * @return IntelligenceListResponse
     */
    public IntelligenceListResponse intelligenceList(IntelligenceListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.intelligenceListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the processing records of a lead group by group ID. The records are sorted in descending order of feedback time.</p>
     * 
     * @param request IntelligenceProcessRecordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return IntelligenceProcessRecordsResponse
     */
    public IntelligenceProcessRecordsResponse intelligenceProcessRecordsWithOptions(IntelligenceProcessRecordsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.groupId)) {
            body.put("GroupId", request.groupId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "IntelligenceProcessRecords"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new IntelligenceProcessRecordsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the processing records of a lead group by group ID. The records are sorted in descending order of feedback time.</p>
     * 
     * @param request IntelligenceProcessRecordsRequest
     * @return IntelligenceProcessRecordsResponse
     */
    public IntelligenceProcessRecordsResponse intelligenceProcessRecords(IntelligenceProcessRecordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.intelligenceProcessRecordsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a lead based on the lead ID.</p>
     * 
     * @param request LeadsDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LeadsDetailResponse
     */
    public LeadsDetailResponse leadsDetailWithOptions(LeadsDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.leadsId)) {
            body.put("LeadsId", request.leadsId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LeadsDetail"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LeadsDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a lead based on the lead ID.</p>
     * 
     * @param request LeadsDetailRequest
     * @return LeadsDetailResponse
     */
    public LeadsDetailResponse leadsDetail(LeadsDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.leadsDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the leads list with pagination. A master account can query all leads under the partner, while an employee account can only query leads assigned to that employee.</p>
     * 
     * @param request LeadsListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LeadsListResponse
     */
    public LeadsListResponse leadsListWithOptions(LeadsListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.assignedEmpId)) {
            body.put("AssignedEmpId", request.assignedEmpId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.businessRelationType)) {
            body.put("BusinessRelationType", request.businessRelationType);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerName)) {
            body.put("CustomerName", request.customerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gmtCreateEnd)) {
            body.put("GmtCreateEnd", request.gmtCreateEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gmtCreateStart)) {
            body.put("GmtCreateStart", request.gmtCreateStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gmtProtectionEndEnd)) {
            body.put("GmtProtectionEndEnd", request.gmtProtectionEndEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.gmtProtectionEndStart)) {
            body.put("GmtProtectionEndStart", request.gmtProtectionEndStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.leadsName)) {
            body.put("LeadsName", request.leadsName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.leadsStatus)) {
            body.put("LeadsStatus", request.leadsStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.leadsTag)) {
            body.put("LeadsTag", request.leadsTag);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderDirection)) {
            body.put("OrderDirection", request.orderDirection);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.orderField)) {
            body.put("OrderField", request.orderField);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            body.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LeadsList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LeadsListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the leads list with pagination. A master account can query all leads under the partner, while an employee account can only query leads assigned to that employee.</p>
     * 
     * @param request LeadsListRequest
     * @return LeadsListResponse
     */
    public LeadsListResponse leadsList(LeadsListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.leadsListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the feedback records for a lead by lead ID, sorted in descending order by time.</p>
     * 
     * @param request LeadsProcessRecordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LeadsProcessRecordsResponse
     */
    public LeadsProcessRecordsResponse leadsProcessRecordsWithOptions(LeadsProcessRecordsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.leadsId)) {
            body.put("LeadsId", request.leadsId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LeadsProcessRecords"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LeadsProcessRecordsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the feedback records for a lead by lead ID, sorted in descending order by time.</p>
     * 
     * @param request LeadsProcessRecordsRequest
     * @return LeadsProcessRecordsResponse
     */
    public LeadsProcessRecordsResponse leadsProcessRecords(LeadsProcessRecordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.leadsProcessRecordsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the registration records of a lead customer based on the lead ID.</p>
     * 
     * @param request LeadsReportRecordsRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LeadsReportRecordsResponse
     */
    public LeadsReportRecordsResponse leadsReportRecordsWithOptions(LeadsReportRecordsRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.leadsId)) {
            body.put("LeadsId", request.leadsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNo)) {
            body.put("PageNo", request.pageNo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LeadsReportRecords"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LeadsReportRecordsResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the registration records of a lead customer based on the lead ID.</p>
     * 
     * @param request LeadsReportRecordsRequest
     * @return LeadsReportRecordsResponse
     */
    public LeadsReportRecordsResponse leadsReportRecords(LeadsReportRecordsRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.leadsReportRecordsWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Submits lead feedback information.</p>
     * 
     * @param request LeadsSubmitFeedbackRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return LeadsSubmitFeedbackResponse
     */
    public LeadsSubmitFeedbackResponse leadsSubmitFeedbackWithOptions(LeadsSubmitFeedbackRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.feedbackInfo)) {
            body.put("FeedbackInfo", request.feedbackInfo);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.feedbackJson)) {
            body.put("FeedbackJson", request.feedbackJson);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.leadsId)) {
            body.put("LeadsId", request.leadsId);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.leadsStatus)) {
            body.put("LeadsStatus", request.leadsStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.noIntentionReason)) {
            body.put("NoIntentionReason", request.noIntentionReason);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "LeadsSubmitFeedback"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new LeadsSubmitFeedbackResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Submits lead feedback information.</p>
     * 
     * @param request LeadsSubmitFeedbackRequest
     * @return LeadsSubmitFeedbackResponse
     */
    public LeadsSubmitFeedbackResponse leadsSubmitFeedback(LeadsSubmitFeedbackRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.leadsSubmitFeedbackWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on outbound call records and returns information such as call records, call statuses, recording playback URLs, and automatic speech recognition (ASR) transcriptions. Data visibility is controlled based on the caller identity: the primary account can view all partner records, department administrators can view records of their department and sub-departments, and regular employees can view only their own records.</p>
     * 
     * @param request OutboundQueryRecordListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return OutboundQueryRecordListResponse
     */
    public OutboundQueryRecordListResponse outboundQueryRecordListWithOptions(OutboundQueryRecordListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.callStatus)) {
            query.put("CallStatus", request.callStatus);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callTimeEnd)) {
            query.put("CallTimeEnd", request.callTimeEnd);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callTimeStart)) {
            query.put("CallTimeStart", request.callTimeStart);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.callerName)) {
            query.put("CallerName", request.callerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerName)) {
            query.put("CustomerName", request.customerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.language)) {
            query.put("Language", request.language);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.leadName)) {
            query.put("LeadName", request.leadName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            query.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            query.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.phoneLast4)) {
            query.put("PhoneLast4", request.phoneLast4);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortField)) {
            query.put("SortField", request.sortField);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.sortOrder)) {
            query.put("SortOrder", request.sortOrder);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.viewPartnerUid)) {
            body.put("ViewPartnerUid", request.viewPartnerUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.viewRamUid)) {
            body.put("ViewRamUid", request.viewRamUid);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "OutboundQueryRecordList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new OutboundQueryRecordListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paging query on outbound call records and returns information such as call records, call statuses, recording playback URLs, and automatic speech recognition (ASR) transcriptions. Data visibility is controlled based on the caller identity: the primary account can view all partner records, department administrators can view records of their department and sub-departments, and regular employees can view only their own records.</p>
     * 
     * @param request OutboundQueryRecordListRequest
     * @return OutboundQueryRecordListResponse
     */
    public OutboundQueryRecordListResponse outboundQueryRecordList(OutboundQueryRecordListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.outboundQueryRecordListWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a visit.</p>
     * 
     * @param request VisitDetailRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VisitDetailResponse
     */
    public VisitDetailResponse visitDetailWithOptions(VisitDetailRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.visitId)) {
            body.put("VisitId", request.visitId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VisitDetail"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VisitDetailResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Queries the details of a visit.</p>
     * 
     * @param request VisitDetailRequest
     * @return VisitDetailResponse
     */
    public VisitDetailResponse visitDetail(VisitDetailRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.visitDetailWithOptions(request, runtime);
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the visit list with paging support.</p>
     * 
     * @param request VisitListRequest
     * @param runtime runtime options for this request RuntimeOptions
     * @return VisitListResponse
     */
    public VisitListResponse visitListWithOptions(VisitListRequest request, com.aliyun.teautil.models.RuntimeOptions runtime) throws Exception {
        com.aliyun.teautil.Common.validateModel(request);
        java.util.Map<String, Object> query = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.creatorName)) {
            query.put("CreatorName", request.creatorName);
        }

        java.util.Map<String, Object> body = new java.util.HashMap<>();
        if (!com.aliyun.teautil.Common.isUnset(request.customerName)) {
            body.put("CustomerName", request.customerName);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.customerUid)) {
            body.put("CustomerUid", request.customerUid);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageNum)) {
            body.put("PageNum", request.pageNum);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.pageSize)) {
            body.put("PageSize", request.pageSize);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.status)) {
            body.put("Status", request.status);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visitBeginDate)) {
            body.put("VisitBeginDate", request.visitBeginDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visitEndDate)) {
            body.put("VisitEndDate", request.visitEndDate);
        }

        if (!com.aliyun.teautil.Common.isUnset(request.visitId)) {
            body.put("VisitId", request.visitId);
        }

        com.aliyun.teaopenapi.models.OpenApiRequest req = com.aliyun.teaopenapi.models.OpenApiRequest.build(TeaConverter.buildMap(
            new TeaPair("query", com.aliyun.openapiutil.Client.query(query)),
            new TeaPair("body", com.aliyun.openapiutil.Client.parseToMap(body))
        ));
        com.aliyun.teaopenapi.models.Params params = com.aliyun.teaopenapi.models.Params.build(TeaConverter.buildMap(
            new TeaPair("action", "VisitList"),
            new TeaPair("version", "2025-02-27"),
            new TeaPair("protocol", "HTTPS"),
            new TeaPair("pathname", "/"),
            new TeaPair("method", "POST"),
            new TeaPair("authType", "AK"),
            new TeaPair("style", "RPC"),
            new TeaPair("reqBodyType", "formData"),
            new TeaPair("bodyType", "json")
        ));
        return TeaModel.toModel(this.callApi(params, req, runtime), new VisitListResponse());
    }

    /**
     * <b>summary</b> : 
     * <p>Performs a paged query on the visit list with paging support.</p>
     * 
     * @param request VisitListRequest
     * @return VisitListResponse
     */
    public VisitListResponse visitList(VisitListRequest request) throws Exception {
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        return this.visitListWithOptions(request, runtime);
    }
}
