// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class InitializeV2AdvanceRequest extends TeaModel {
    /**
     * <p><warning>This feature is not supported by the <strong>Web SDK</strong>. To use this feature, refer to the App SDK integration guide.</warning></p>
     * <p>Specifies whether to enable strict face quality detection. Valid values:</p>
     * <ul>
     * <li>Y: Enable. This is the default value.</li>
     * <li>N: Disable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("AppQualityCheck")
    public String appQualityCheck;

    /**
     * <p>Specifies whether to enable authoritative identity verification. Currently, this feature applies only to the second-generation identity cards of the Chinese mainland. This parameter is applicable to IDV products.</p>
     * 
     * <strong>example:</strong>
     * <p>T</p>
     */
    @NameInMap("Authorize")
    public String authorize;

    /**
     * <p>The automatic document page classification configuration. This parameter takes effect only when DocType is set to a country or region code. You can specify the pages to be captured based on the specific document type code. For documents that are not configured, only the front side is captured.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;BRA01001&quot;:&quot;01&quot;,&quot;BRA01002&quot;:&quot;01,02&quot;}</p>
     */
    @NameInMap("AutoDocPageConfig")
    public String autoDocPageConfig;

    /**
     * <p>Specifies whether to enable automatic registration.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("AutoRegistration")
    public String autoRegistration;

    /**
     * <p>The security token used for anti-replay and anti-tampering verification. If you specify this parameter, the CallbackToken field is displayed in the callback URL.</p>
     * 
     * <strong>example:</strong>
     * <p>7ca5c68d869344ea8eeb30cdfd544544-6358700</p>
     */
    @NameInMap("CallbackToken")
    public String callbackToken;

    /**
     * <p>The callback URL for authentication result notifications. The default callback request method is GET, and the callback URL must start with https. After the authentication is completed, the platform calls back this URL and automatically appends the transactionId, passed, and subcode fields.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.aliyun.com?callbackToken=1000004826&transactionId=shaxxxx&passed=Y&subCode=200">https://www.aliyun.com?callbackToken=1000004826&amp;transactionId=shaxxxx&amp;passed=Y&amp;subCode=200</a></p>
     */
    @NameInMap("CallbackUrl")
    public String callbackUrl;

    /**
     * <p>Specifies whether to enable the adaptive color-changing window border. Valid values:</p>
     * <ul>
     * <li><strong>Y</strong>: Enable.</li>
     * <li><strong>N</strong>: Disable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("ChameleonFrameEnable")
    public String chameleonFrameEnable;

    /**
     * <p>Specifies whether to crop the image. This parameter is applicable to IDV products.</p>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("Crop")
    public String crop;

    /**
     * <p>The date of birth on the document, in the YYMMDD format (6 digits).</p>
     * <p>This parameter is required when <strong>MRTDInput</strong> is set to <strong>2</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>900101</p>
     */
    @NameInMap("DateOfBirth")
    public String dateOfBirth;

    /**
     * <p>The expiration date on the document, in the YYMMDD format (6 digits).</p>
     * <p>This parameter is required when <strong>MRTDInput</strong> is set to <strong>2</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>301231</p>
     */
    @NameInMap("DateOfExpiry")
    public String dateOfExpiry;

    /**
     * <p>The real name of the user.</p>
     * 
     * <strong>example:</strong>
     * <p>Zhang**</p>
     */
    @NameInMap("DocName")
    public String docName;

    /**
     * <p>The document number of the user.</p>
     * 
     * <strong>example:</strong>
     * <p>410***************</p>
     */
    @NameInMap("DocNo")
    public String docNo;

    /**
     * <p>The custom configuration passed by the customer to specify whether to capture more pages.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;OCR_ID_BACK&quot;]</p>
     */
    @NameInMap("DocPageConfig")
    public java.util.List<String> docPageConfig;

    /**
     * <p>The photo capture mode for document collection. Valid values:</p>
     * <ul>
     * <li>manual: Manual capture.</li>
     * <li>auto: Automatic capture. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>manual</p>
     */
    @NameInMap("DocScanMode")
    public String docScanMode;

    /**
     * <p>The type of the identity document.</p>
     * <blockquote>
     * <p>For the eKYC_PRO and ID_OCR_MAX solutions, see the official documentation: <a href="https://www.alibabacloud.com/help/zh/ekyc/latest/certificate-code-table?spm=a2c63.p38356.help-menu-445633.d_2_8_2_0.279147abwKAWbr">https://www.alibabacloud.com/help/zh/ekyc/latest/certificate-code-table?spm=a2c63.p38356.help-menu-445633.d_2_8_2_0.279147abwKAWbr</a></p>
     * </blockquote>
     * <blockquote>
     * <p>For the ID_OCR, eKYC, and eYKC_MIN solutions, see the identity document type list in the official documentation: <a href="https://www.alibabacloud.com/help/zh/ekyc/latest/gnhekqy05ni51m4c?spm=a2c63.p38356.help-menu-445633.d_2_3_1_0_0_0.6243244777KoZ7">https://www.alibabacloud.com/help/zh/ekyc/latest/gnhekqy05ni51m4c?spm=a2c63.p38356.help-menu-445633.d_2_3_1_0_0_0.6243244777KoZ7</a></p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>00000001</p>
     */
    @NameInMap("DocType")
    public String docType;

    /**
     * <p>Specifies whether to store a video as evidence. Valid values:</p>
     * <ul>
     * <li><p>N: No. This is the default value.</p>
     * </li>
     * <li><p>Y: Yes. During the authentication process, a video of the user&quot;s face scanning process (a 1- to 2-second video file) is captured and returned by using the query operation.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>Note: Because video files are large, the system discards the video file when the network is unstable to prioritize the transmission of images required for authentication.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("DocVideo")
    public String docVideo;

    /**
     * <p>The document number.</p>
     * <p>This parameter is required when <strong>MRTDInput</strong> is set to <strong>2</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>610112**********0012</p>
     */
    @NameInMap("DocumentNumber")
    public String documentNumber;

    /**
     * <p>Specifies whether the recognition result page can be edited during the document OCR phase. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: Not editable.</p>
     * </li>
     * <li><p><strong>1</strong>: Editable. This is the default value.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("EditOcrResult")
    public String editOcrResult;

    /**
     * <p>The Indonesian email address. This field takes effect only when Authorize is set to T.</p>
     * <blockquote>
     * <p>Note
     * This field is required only when the Indonesian data source is enabled.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:evxxx@imigxxxxx.go.id">evxxx@imigxxxxx.go.id</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The experience code.</p>
     * 
     * <strong>example:</strong>
     * <p>9be7b7d0180041219e5ab03ac6dab5fb</p>
     */
    @NameInMap("ExperienceCode")
    public String experienceCode;

    /**
     * <p>Specifies whether to return additional face attribute information. Valid values:</p>
     * <ul>
     * <li>N: Do not return. This is the default value.</li>
     * <li>Y: Return. The result is located in Result.ExtFaceInfo.FaceAttributeInfo.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("FaceAttributeCheck")
    public String faceAttributeCheck;

    /**
     * <p>The face libraries to be compared.</p>
     * 
     * <strong>example:</strong>
     * <p>0e0c34a77f</p>
     */
    @NameInMap("FaceGroupCodes")
    public String faceGroupCodes;

    /**
     * <p>The Base64-encoded string of the photo. If you choose to pass the face photo by using the FacePictureBase64 parameter, check the photo size and do not pass an excessively large photo.</p>
     * 
     * <strong>example:</strong>
     * <p>Base64</p>
     */
    @NameInMap("FacePictureBase64")
    public String facePictureBase64;

    /**
     * <p>The file stream of the face photo.</p>
     * 
     * <strong>example:</strong>
     * <p>InputStream</p>
     */
    @NameInMap("FacePictureFile")
    public java.io.InputStream facePictureFileObject;

    /**
     * <p>The URL of the face photo. The URL must be an HTTP or HTTPS link accessible over the Internet.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://digital-face-prod8.oss-cn-hangzhou.aliyuncs.com/1669520556530-expo/default/face/20221127114236530_w3kx2e6t.jpg">https://digital-face-prod8.oss-cn-hangzhou.aliyuncs.com/1669520556530-expo/default/face/20221127114236530_w3kx2e6t.jpg</a></p>
     */
    @NameInMap("FacePictureUrl")
    public String facePictureUrl;

    /**
     * <p>The face library used for registration.</p>
     * 
     * <strong>example:</strong>
     * <p>0e0c34a77f</p>
     */
    @NameInMap("FaceRegisterGroupCode")
    public String faceRegisterGroupCode;

    /**
     * <p>The threshold for face verification.</p>
     * 
     * <strong>example:</strong>
     * <p>0.5</p>
     */
    @NameInMap("FaceVerifyThreshold")
    public String faceVerifyThreshold;

    /**
     * <p>The quality of the face image. This parameter is applicable to IDV products.</p>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("IdFaceQuality")
    public String idFaceQuality;

    /**
     * <p>Specifies whether to enable document anti-spoofing detection. This parameter is applicable to IDV products.</p>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("IdSpoof")
    public String idSpoof;

    /**
     * <p>The custom threshold mode for OCR quality detection. Valid values:</p>
     * <ul>
     * <li>0: System default.</li>
     * <li>1: Strict mode.</li>
     * <li>2: Loose mode.</li>
     * <li>3: Disable quality detection. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("IdThreshold")
    public String idThreshold;

    /**
     * <p>The forced centering configuration. Specifies whether to intercept the request when the terminal detects an off-center face. Valid values:</p>
     * <ul>
     * <li>Y: Intercept. The client prompts the user to scan their face again.</li>
     * <li>N: Do not intercept. The system extracts the largest face from the face scanning screen and sends it to the server for security detection. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("IsForceFaceCentered")
    public String isForceFaceCentered;

    /**
     * <p>The language configuration. This parameter is applicable to IDV products.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("LanguageConfig")
    public String languageConfig;

    /**
     * <p>The input source of the Machine Readable Travel Document (MRTD) verification parameters. This parameter is required to decrypt information when NFC reads the document chip information. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: User input.</p>
     * </li>
     * <li><p><strong>1</strong>: OCR reading.</p>
     * </li>
     * <li><p><strong>2</strong>: API input.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("MRTDInput")
    public String MRTDInput;

    /**
     * <p>The custom unique business identifier on the merchant side, which is used for subsequent troubleshooting. The value can contain letters and digits, and must be up to 32 characters in length. Make sure that the value is unique.</p>
     * 
     * <strong>example:</strong>
     * <p>e0c34a***353888</p>
     */
    @NameInMap("MerchantBizId")
    public String merchantBizId;

    /**
     * <p>Your custom user ID or another identifier that can identify a specific user, such as a mobile phone number or an email address. We strongly recommend that you desensitize the value of this field in advance, for example, by hashing the value.</p>
     * 
     * <strong>example:</strong>
     * <p>1221****6543</p>
     */
    @NameInMap("MerchantUserId")
    public String merchantUserId;

    /**
     * <p>The Metainfo environment parameter, which must be obtained by using the client SDK.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;bioMetaInfo&quot;:&quot;4.1.0:2916352,0&quot;,&quot;deviceType&quot;:&quot;web&quot;,&quot;ua&quot;:&quot;Mozilla/5.0&quot;}</p>
     */
    @NameInMap("MetaInfo")
    public String metaInfo;

    /**
     * <p>The Indonesian phone number. The format must be verified, starting with +62 followed by 9 to 11 digits. This field takes effect only when Authorize is set to T.</p>
     * <blockquote>
     * <ul>
     * <li>This field is required only when the Indonesian data source is enabled.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>+6281293671234</p>
     */
    @NameInMap("Mobile")
    public String mobile;

    /**
     * <p>The type of liveness detection to be performed. Valid values:</p>
     * <ul>
     * <li><p><strong>LIVENESS</strong>: Liveness detection based on blinking actions. This is the default value.</p>
     * </li>
     * <li><p><strong>PHOTINUS_LIVENESS</strong>: Dual liveness detection based on blinking actions and photinus liveness.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>For the supported SDK versions for integration, see <a href="https://www.alibabacloud.com/help/zh/ekyc/latest/sdk-publishing-record?spm=a2c63.p38356.0.i99">SDK release notes</a>.</li>
     * <li>Dual photinus liveness detection is not supported on the PC client.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>PHOTINUS_LIVENESS</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>Specifies whether to intercept the request when the terminal detects multiple faces. Valid values:</p>
     * <ul>
     * <li>Y: Intercept. The client prompts the user to scan their face again.</li>
     * <li>N: Do not intercept. The system extracts the largest face from the face scanning screen and sends it to the server for security detection. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("NeedMultiFaceCheck")
    public String needMultiFaceCheck;

    /**
     * <p>Specifies whether to enable optical character recognition (OCR). This parameter is applicable to IDV products.</p>
     * 
     * <strong>example:</strong>
     * <p>Y</p>
     */
    @NameInMap("Ocr")
    public String ocr;

    /**
     * <p>Specifies whether to return additional standardized format fields for OCR recognition. Valid values:</p>
     * <p>0: No. This is the default value.</p>
     * <p>1: Yes.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("OcrValueStandard")
    public String ocrValueStandard;

    /**
     * <p>The configuration of the pages to be captured. Separate multiple pages with commas (,). Valid values:</p>
     * <ul>
     * <li><p><strong>01</strong>: The portrait side of the identity document.</p>
     * </li>
     * <li><p><strong>01,02</strong>: The portrait side and the back side of the identity document.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>Note: When this value is set to 01,02, only Chinese and Vietnamese identity cards are currently supported.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>01</p>
     */
    @NameInMap("Pages")
    public String pages;

    /**
     * <p>Specifies whether to allow degraded processing when compatibility issues occur during mobile H5 authentication. Valid values:</p>
     * <ul>
     * <li><p><strong>url</strong>: Degradation is supported. The page displays the authentication URL, and the user can copy the URL to open it or switch to another browser to continue the authentication. This is the default value.</p>
     * </li>
     * <li><p><strong>keep</strong>: Degradation is not supported. The system directly returns the error cause and ends the authentication flow.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>This switch is not supported on the PC client.</li>
     * <li>If your business scenario uses an in-app web page for authentication, we recommend setting this parameter to keep to prevent URL degradation.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>url</p>
     */
    @NameInMap("ProcedurePriority")
    public String procedurePriority;

    /**
     * <p>The product solution to be integrated.</p>
     * <blockquote>
     * <p>Note For more information, see the official documentation: <a href="https://www.alibabacloud.com/help/zh/ekyc/latest/product-introduction?spm=a2c63.p38356.0.i1">https://www.alibabacloud.com/help/zh/ekyc/latest/product-introduction?spm=a2c63.p38356.0.i1</a></p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>eKYC</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    /**
     * <p>The sequence of document and face verification. Valid values:</p>
     * <ul>
     * <li>DOC_FACE: Document verification followed by face verification. This is the default value.</li>
     * <li>FACE_DOC: Face verification followed by document verification.</li>
     * </ul>
     * <p>Note: This parameter is required only when ProductCode is set to KYC_GLOBAL.</p>
     * 
     * <strong>example:</strong>
     * <p>DOC_FACE</p>
     */
    @NameInMap("ProductFlow")
    public String productFlow;

    /**
     * <p>The number of duplicate faces to be returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ReturnFaces")
    public String returnFaces;

    /**
     * <p>The client-side callback URL.</p>
     * 
     * <strong>example:</strong>
     * <p>http*****</p>
     */
    @NameInMap("ReturnUrl")
    public String returnUrl;

    /**
     * <p>Specifies whether to save the face photo.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SaveFacePicture")
    public String saveFacePicture;

    /**
     * <p>The scene code. This parameter is applicable to IDV products.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("SceneCode")
    public String sceneCode;

    @NameInMap("SceneId")
    public String sceneId;

    /**
     * <p>The pattern that represents different security levels of the authentication flow. Valid values:</p>
     * <p>01: Normal pattern. This is the default value.
     * 02: safe mode. This is a relatively strict pattern and is active in high-risk scenarios. This parameter is applicable to IDV products.</p>
     * 
     * <strong>example:</strong>
     * <p>01</p>
     */
    @NameInMap("SecurityLevel")
    public String securityLevel;

    /**
     * <p>Specifies whether to display the album upload entry during the document OCR phase. Valid values:</p>
     * <ul>
     * <li><p><strong>1</strong>: Display. This is the default value.</p>
     * </li>
     * <li><p><strong>0</strong>: Do not display.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ShowAlbumIcon")
    public String showAlbumIcon;

    /**
     * <p>Specifies whether to display the guide page. Valid values:</p>
     * <ul>
     * <li><p><strong>1</strong>: Display. This is the default value.</p>
     * </li>
     * <li><p><strong>0</strong>: Do not display.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ShowGuidePage")
    public String showGuidePage;

    /**
     * <p>Specifies whether to display the recognition result page during the document OCR phase. Valid values:</p>
     * <ul>
     * <li><p><strong>1</strong>: Display. This is the default value.</p>
     * </li>
     * <li><p><strong>0</strong>: Do not display.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ShowOcrResult")
    public String showOcrResult;

    /**
     * <p>The custom UI configuration. Convert your custom UI configuration into a JSON string based on the configuration template, and pass it by using this operation. For more information, see <a href="https://www.alibabacloud.com/help/zh/ekyc/latest/idv-kyc-custom-skin?spm=a2c63.p38356.0.i60">Customize IDV UI styles</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;guidepage:&quot;: {<strong><strong>}, 
     *   &quot;ocrPage&quot;: {</strong></strong>},
     *   &quot;ocrResultPage&quot;: [<strong><strong>],
     *   &quot;facePage&quot;: {</strong></strong>},
     * }</p>
     */
    @NameInMap("StyleConfig")
    public String styleConfig;

    /**
     * <p>The Base64-encoded string of the portrait photo.</p>
     * 
     * <strong>example:</strong>
     * <p>base64</p>
     */
    @NameInMap("TargetFacePicture")
    public String targetFacePicture;

    /**
     * <p>The file stream of the face photo in the base library.</p>
     * 
     * <strong>example:</strong>
     * <p>InputStream</p>
     */
    @NameInMap("TargetFacePictureFile")
    public java.io.InputStream targetFacePictureFileObject;

    /**
     * <p>The URL of the portrait photo. The URL must be an HTTP or HTTPS link accessible over the Internet.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.xxxxx.com/1.jpg">https://www.xxxxx.com/1.jpg</a></p>
     */
    @NameInMap("TargetFacePictureUrl")
    public String targetFacePictureUrl;

    /**
     * <p>The custom action pool configuration for liveness detection. This parameter is required when Model is set to TEMPLATE.
     * Configuration rules: Separate multiple action codes with commas (,). Best Practices: We recommend that you include at least one frontal face action (such as blinking) and keep the total number of actions to a maximum of 3.
     * Action lookup table:</p>
     * <ul>
     * <li>Blink: 01</li>
     * <li>Open Mouth: 02</li>
     * <li>Shake Head Left: 03</li>
     * <li>Shake Head Right: 04</li>
     * <li>Move Farther: 05</li>
     * <li>Move Closer: 06</li>
     * <li>Photinus: 07</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>01,02,07</p>
     */
    @NameInMap("TemplateConfig")
    public String templateConfig;

    /**
     * <p><strong>[Deprecated]</strong> The random mode is no longer recommended, and this field is deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TemplateRanCount")
    public String templateRanCount;

    /**
     * <p>The execution sequence of liveness detection actions in TemplateConfig. This parameter is required when Model is set to TEMPLATE. Valid values:</p>
     * <ul>
     * <li>Seq: Execute from left to right in the sequence configured in TemplateConfig.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Seq</p>
     */
    @NameInMap("TemplateType")
    public String templateType;

    /**
     * <p>Specifies whether to use the current face to overwrite the existing face when MerchantUserId already exists during automatic registration. Valid values:</p>
     * <ul>
     * <li>Y: Overwrite.</li>
     * <li>N: Do not overwrite, and return a message indicating that the UserId already exists.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("UpdateFaceIfUserExists")
    public String updateFaceIfUserExists;

    /**
     * <p>Specifies whether to enable NFC verification when <strong>DocType</strong> is set to 01000000 (global passport). Valid values:</p>
     * <ul>
     * <li><strong>Y</strong>: Enable.</li>
     * <li><strong>N</strong>: Disable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>N</p>
     */
    @NameInMap("UseNFC")
    public String useNFC;

    /**
     * <p>The type of verification.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("VerifyModel")
    public String verifyModel;

    public static InitializeV2AdvanceRequest build(java.util.Map<String, ?> map) throws Exception {
        InitializeV2AdvanceRequest self = new InitializeV2AdvanceRequest();
        return TeaModel.build(map, self);
    }

    public InitializeV2AdvanceRequest setAppQualityCheck(String appQualityCheck) {
        this.appQualityCheck = appQualityCheck;
        return this;
    }
    public String getAppQualityCheck() {
        return this.appQualityCheck;
    }

    public InitializeV2AdvanceRequest setAuthorize(String authorize) {
        this.authorize = authorize;
        return this;
    }
    public String getAuthorize() {
        return this.authorize;
    }

    public InitializeV2AdvanceRequest setAutoDocPageConfig(String autoDocPageConfig) {
        this.autoDocPageConfig = autoDocPageConfig;
        return this;
    }
    public String getAutoDocPageConfig() {
        return this.autoDocPageConfig;
    }

    public InitializeV2AdvanceRequest setAutoRegistration(String autoRegistration) {
        this.autoRegistration = autoRegistration;
        return this;
    }
    public String getAutoRegistration() {
        return this.autoRegistration;
    }

    public InitializeV2AdvanceRequest setCallbackToken(String callbackToken) {
        this.callbackToken = callbackToken;
        return this;
    }
    public String getCallbackToken() {
        return this.callbackToken;
    }

    public InitializeV2AdvanceRequest setCallbackUrl(String callbackUrl) {
        this.callbackUrl = callbackUrl;
        return this;
    }
    public String getCallbackUrl() {
        return this.callbackUrl;
    }

    public InitializeV2AdvanceRequest setChameleonFrameEnable(String chameleonFrameEnable) {
        this.chameleonFrameEnable = chameleonFrameEnable;
        return this;
    }
    public String getChameleonFrameEnable() {
        return this.chameleonFrameEnable;
    }

    public InitializeV2AdvanceRequest setCrop(String crop) {
        this.crop = crop;
        return this;
    }
    public String getCrop() {
        return this.crop;
    }

    public InitializeV2AdvanceRequest setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
        return this;
    }
    public String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public InitializeV2AdvanceRequest setDateOfExpiry(String dateOfExpiry) {
        this.dateOfExpiry = dateOfExpiry;
        return this;
    }
    public String getDateOfExpiry() {
        return this.dateOfExpiry;
    }

    public InitializeV2AdvanceRequest setDocName(String docName) {
        this.docName = docName;
        return this;
    }
    public String getDocName() {
        return this.docName;
    }

    public InitializeV2AdvanceRequest setDocNo(String docNo) {
        this.docNo = docNo;
        return this;
    }
    public String getDocNo() {
        return this.docNo;
    }

    public InitializeV2AdvanceRequest setDocPageConfig(java.util.List<String> docPageConfig) {
        this.docPageConfig = docPageConfig;
        return this;
    }
    public java.util.List<String> getDocPageConfig() {
        return this.docPageConfig;
    }

    public InitializeV2AdvanceRequest setDocScanMode(String docScanMode) {
        this.docScanMode = docScanMode;
        return this;
    }
    public String getDocScanMode() {
        return this.docScanMode;
    }

    public InitializeV2AdvanceRequest setDocType(String docType) {
        this.docType = docType;
        return this;
    }
    public String getDocType() {
        return this.docType;
    }

    public InitializeV2AdvanceRequest setDocVideo(String docVideo) {
        this.docVideo = docVideo;
        return this;
    }
    public String getDocVideo() {
        return this.docVideo;
    }

    public InitializeV2AdvanceRequest setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
        return this;
    }
    public String getDocumentNumber() {
        return this.documentNumber;
    }

    public InitializeV2AdvanceRequest setEditOcrResult(String editOcrResult) {
        this.editOcrResult = editOcrResult;
        return this;
    }
    public String getEditOcrResult() {
        return this.editOcrResult;
    }

    public InitializeV2AdvanceRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public InitializeV2AdvanceRequest setExperienceCode(String experienceCode) {
        this.experienceCode = experienceCode;
        return this;
    }
    public String getExperienceCode() {
        return this.experienceCode;
    }

    public InitializeV2AdvanceRequest setFaceAttributeCheck(String faceAttributeCheck) {
        this.faceAttributeCheck = faceAttributeCheck;
        return this;
    }
    public String getFaceAttributeCheck() {
        return this.faceAttributeCheck;
    }

    public InitializeV2AdvanceRequest setFaceGroupCodes(String faceGroupCodes) {
        this.faceGroupCodes = faceGroupCodes;
        return this;
    }
    public String getFaceGroupCodes() {
        return this.faceGroupCodes;
    }

    public InitializeV2AdvanceRequest setFacePictureBase64(String facePictureBase64) {
        this.facePictureBase64 = facePictureBase64;
        return this;
    }
    public String getFacePictureBase64() {
        return this.facePictureBase64;
    }

    public InitializeV2AdvanceRequest setFacePictureFileObject(java.io.InputStream facePictureFileObject) {
        this.facePictureFileObject = facePictureFileObject;
        return this;
    }
    public java.io.InputStream getFacePictureFileObject() {
        return this.facePictureFileObject;
    }

    public InitializeV2AdvanceRequest setFacePictureUrl(String facePictureUrl) {
        this.facePictureUrl = facePictureUrl;
        return this;
    }
    public String getFacePictureUrl() {
        return this.facePictureUrl;
    }

    public InitializeV2AdvanceRequest setFaceRegisterGroupCode(String faceRegisterGroupCode) {
        this.faceRegisterGroupCode = faceRegisterGroupCode;
        return this;
    }
    public String getFaceRegisterGroupCode() {
        return this.faceRegisterGroupCode;
    }

    public InitializeV2AdvanceRequest setFaceVerifyThreshold(String faceVerifyThreshold) {
        this.faceVerifyThreshold = faceVerifyThreshold;
        return this;
    }
    public String getFaceVerifyThreshold() {
        return this.faceVerifyThreshold;
    }

    public InitializeV2AdvanceRequest setIdFaceQuality(String idFaceQuality) {
        this.idFaceQuality = idFaceQuality;
        return this;
    }
    public String getIdFaceQuality() {
        return this.idFaceQuality;
    }

    public InitializeV2AdvanceRequest setIdSpoof(String idSpoof) {
        this.idSpoof = idSpoof;
        return this;
    }
    public String getIdSpoof() {
        return this.idSpoof;
    }

    public InitializeV2AdvanceRequest setIdThreshold(String idThreshold) {
        this.idThreshold = idThreshold;
        return this;
    }
    public String getIdThreshold() {
        return this.idThreshold;
    }

    public InitializeV2AdvanceRequest setIsForceFaceCentered(String isForceFaceCentered) {
        this.isForceFaceCentered = isForceFaceCentered;
        return this;
    }
    public String getIsForceFaceCentered() {
        return this.isForceFaceCentered;
    }

    public InitializeV2AdvanceRequest setLanguageConfig(String languageConfig) {
        this.languageConfig = languageConfig;
        return this;
    }
    public String getLanguageConfig() {
        return this.languageConfig;
    }

    public InitializeV2AdvanceRequest setMRTDInput(String MRTDInput) {
        this.MRTDInput = MRTDInput;
        return this;
    }
    public String getMRTDInput() {
        return this.MRTDInput;
    }

    public InitializeV2AdvanceRequest setMerchantBizId(String merchantBizId) {
        this.merchantBizId = merchantBizId;
        return this;
    }
    public String getMerchantBizId() {
        return this.merchantBizId;
    }

    public InitializeV2AdvanceRequest setMerchantUserId(String merchantUserId) {
        this.merchantUserId = merchantUserId;
        return this;
    }
    public String getMerchantUserId() {
        return this.merchantUserId;
    }

    public InitializeV2AdvanceRequest setMetaInfo(String metaInfo) {
        this.metaInfo = metaInfo;
        return this;
    }
    public String getMetaInfo() {
        return this.metaInfo;
    }

    public InitializeV2AdvanceRequest setMobile(String mobile) {
        this.mobile = mobile;
        return this;
    }
    public String getMobile() {
        return this.mobile;
    }

    public InitializeV2AdvanceRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public InitializeV2AdvanceRequest setNeedMultiFaceCheck(String needMultiFaceCheck) {
        this.needMultiFaceCheck = needMultiFaceCheck;
        return this;
    }
    public String getNeedMultiFaceCheck() {
        return this.needMultiFaceCheck;
    }

    public InitializeV2AdvanceRequest setOcr(String ocr) {
        this.ocr = ocr;
        return this;
    }
    public String getOcr() {
        return this.ocr;
    }

    public InitializeV2AdvanceRequest setOcrValueStandard(String ocrValueStandard) {
        this.ocrValueStandard = ocrValueStandard;
        return this;
    }
    public String getOcrValueStandard() {
        return this.ocrValueStandard;
    }

    public InitializeV2AdvanceRequest setPages(String pages) {
        this.pages = pages;
        return this;
    }
    public String getPages() {
        return this.pages;
    }

    public InitializeV2AdvanceRequest setProcedurePriority(String procedurePriority) {
        this.procedurePriority = procedurePriority;
        return this;
    }
    public String getProcedurePriority() {
        return this.procedurePriority;
    }

    public InitializeV2AdvanceRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public InitializeV2AdvanceRequest setProductFlow(String productFlow) {
        this.productFlow = productFlow;
        return this;
    }
    public String getProductFlow() {
        return this.productFlow;
    }

    public InitializeV2AdvanceRequest setReturnFaces(String returnFaces) {
        this.returnFaces = returnFaces;
        return this;
    }
    public String getReturnFaces() {
        return this.returnFaces;
    }

    public InitializeV2AdvanceRequest setReturnUrl(String returnUrl) {
        this.returnUrl = returnUrl;
        return this;
    }
    public String getReturnUrl() {
        return this.returnUrl;
    }

    public InitializeV2AdvanceRequest setSaveFacePicture(String saveFacePicture) {
        this.saveFacePicture = saveFacePicture;
        return this;
    }
    public String getSaveFacePicture() {
        return this.saveFacePicture;
    }

    public InitializeV2AdvanceRequest setSceneCode(String sceneCode) {
        this.sceneCode = sceneCode;
        return this;
    }
    public String getSceneCode() {
        return this.sceneCode;
    }

    public InitializeV2AdvanceRequest setSceneId(String sceneId) {
        this.sceneId = sceneId;
        return this;
    }
    public String getSceneId() {
        return this.sceneId;
    }

    public InitializeV2AdvanceRequest setSecurityLevel(String securityLevel) {
        this.securityLevel = securityLevel;
        return this;
    }
    public String getSecurityLevel() {
        return this.securityLevel;
    }

    public InitializeV2AdvanceRequest setShowAlbumIcon(String showAlbumIcon) {
        this.showAlbumIcon = showAlbumIcon;
        return this;
    }
    public String getShowAlbumIcon() {
        return this.showAlbumIcon;
    }

    public InitializeV2AdvanceRequest setShowGuidePage(String showGuidePage) {
        this.showGuidePage = showGuidePage;
        return this;
    }
    public String getShowGuidePage() {
        return this.showGuidePage;
    }

    public InitializeV2AdvanceRequest setShowOcrResult(String showOcrResult) {
        this.showOcrResult = showOcrResult;
        return this;
    }
    public String getShowOcrResult() {
        return this.showOcrResult;
    }

    public InitializeV2AdvanceRequest setStyleConfig(String styleConfig) {
        this.styleConfig = styleConfig;
        return this;
    }
    public String getStyleConfig() {
        return this.styleConfig;
    }

    public InitializeV2AdvanceRequest setTargetFacePicture(String targetFacePicture) {
        this.targetFacePicture = targetFacePicture;
        return this;
    }
    public String getTargetFacePicture() {
        return this.targetFacePicture;
    }

    public InitializeV2AdvanceRequest setTargetFacePictureFileObject(java.io.InputStream targetFacePictureFileObject) {
        this.targetFacePictureFileObject = targetFacePictureFileObject;
        return this;
    }
    public java.io.InputStream getTargetFacePictureFileObject() {
        return this.targetFacePictureFileObject;
    }

    public InitializeV2AdvanceRequest setTargetFacePictureUrl(String targetFacePictureUrl) {
        this.targetFacePictureUrl = targetFacePictureUrl;
        return this;
    }
    public String getTargetFacePictureUrl() {
        return this.targetFacePictureUrl;
    }

    public InitializeV2AdvanceRequest setTemplateConfig(String templateConfig) {
        this.templateConfig = templateConfig;
        return this;
    }
    public String getTemplateConfig() {
        return this.templateConfig;
    }

    public InitializeV2AdvanceRequest setTemplateRanCount(String templateRanCount) {
        this.templateRanCount = templateRanCount;
        return this;
    }
    public String getTemplateRanCount() {
        return this.templateRanCount;
    }

    public InitializeV2AdvanceRequest setTemplateType(String templateType) {
        this.templateType = templateType;
        return this;
    }
    public String getTemplateType() {
        return this.templateType;
    }

    public InitializeV2AdvanceRequest setUpdateFaceIfUserExists(String updateFaceIfUserExists) {
        this.updateFaceIfUserExists = updateFaceIfUserExists;
        return this;
    }
    public String getUpdateFaceIfUserExists() {
        return this.updateFaceIfUserExists;
    }

    public InitializeV2AdvanceRequest setUseNFC(String useNFC) {
        this.useNFC = useNFC;
        return this;
    }
    public String getUseNFC() {
        return this.useNFC;
    }

    public InitializeV2AdvanceRequest setVerifyModel(String verifyModel) {
        this.verifyModel = verifyModel;
        return this;
    }
    public String getVerifyModel() {
        return this.verifyModel;
    }

}
