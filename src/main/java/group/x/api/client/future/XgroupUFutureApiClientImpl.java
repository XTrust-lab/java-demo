package group.x.api.client.future;

import group.x.api.client.HttpProxyProperties;
import group.x.api.client.XgroupOkHttpClientBuilder;
import group.x.api.interceptor.XgroupFutureOkHttpInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;


/**
 * U-BASE future
 * @author xgroup
 * @create 2023/9/20 12:18
 */
public class XgroupUFutureApiClientImpl extends AbstractXgroupFutureApiClient {

    private final static String API_URL = "https://fapi.x.group";

    private final XgroupFutureApiService service;

    public XgroupUFutureApiClientImpl(HttpProxyProperties proxyProperties){
        Retrofit retrofit =
                new Retrofit.Builder()
                        .baseUrl(API_URL)
                        .client(XgroupOkHttpClientBuilder.build(proxyProperties,new XgroupFutureOkHttpInterceptor()))
                        .addConverterFactory(JacksonConverterFactory.create())
                        .build();
        service = retrofit.create(XgroupFutureApiService.class);
    }

    @Override
    XgroupFutureApiService getService() {
        return service;
    }


}
