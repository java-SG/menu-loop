package App.Utility.Dynamics;

import App.Utility.Interfaces.MethodsAsOptions;
import App.Utility.Interfaces.Options;
import App.Utility.Menu.Menu;

import java.lang.reflect.Method;
import java.util.*;

import static App.Utility.Generic.Validate.testMethod;
import static App.Utility.Generic.Validate.verifyMethod;

public class DynamicOptions extends HashMap<Integer, DynamicMethod> implements Options {

    private void buildMethodList(
            Menu menu,
            DynamicOptions dynamicOptions,
            MethodsAsOptions options,
            Method[] methods)
    {
        List<DynamicMethod> generatedMethodList = new ArrayList<>();
        for (Method method : methods) {
            if (verifyMethod(method)) continue;
            DynamicMethod dynamicMethod = new DynamicMethod();
            DynamicReturnType dynamicReturnType = new DynamicReturnType();
            Boolean test = testMethod(method, dynamicMethod, dynamicReturnType, options);
            if (Boolean.TRUE.equals(test)) {
                addActiveMethod(method, dynamicReturnType, generatedMethodList);
            }
        }
        generatedMethodList.sort(
                Comparator.comparing(
                        method -> method.keySet().iterator().next().getName()
                )
        );
        setDynamicOptions(generatedMethodList);
    }
    public void refreshDynamicOptions(Menu menu, MethodsAsOptions methodOptions, Method[] methods) {
        buildMethodList(menu, this, methodOptions, methods);
    }
    private void setDynamicOptions(List<DynamicMethod> generatedMethodList) {
        clear();
        int i = 1;
        for (DynamicMethod method : generatedMethodList) {
            put(i++, method);
        }
    }

    /* Helper method for building method list */
    private void addActiveMethod(
            Method method,
            DynamicReturnType dynamicReturnType,
            List<DynamicMethod> generatedMethodList
    ) {
        DynamicMethod activeMethod = new DynamicMethod();
        activeMethod.put(method, dynamicReturnType);
        generatedMethodList.add(activeMethod);
    }

}
