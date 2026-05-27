package org.example.springAOP.proxyAOP;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class Sniffer implements MethodInterceptor {

    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {
        Object[] args = invocation.getArguments();
        String message = (String) args[0];
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append("Сообщение перехвачено " + message);
        args[0] = stringBuffer.toString();
        return invocation.proceed();
    }
}
