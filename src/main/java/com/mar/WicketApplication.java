package com.mar;

import com.mar.page.AppPage;
import org.apache.wicket.*;
import org.apache.wicket.protocol.http.*;

public class WicketApplication extends WebApplication {

    @Override
    public Class<? extends Page> getHomePage() {
        return AppPage.class;
    }

    @Override
    protected void init() {
        super.init();
    }
}