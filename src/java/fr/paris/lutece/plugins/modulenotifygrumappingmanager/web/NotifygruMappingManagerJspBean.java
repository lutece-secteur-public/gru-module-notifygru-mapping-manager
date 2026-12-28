/*
 * Copyright (c) 2002-2017, Mairie de Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */

package fr.paris.lutece.plugins.modulenotifygrumappingmanager.web;

import java.util.List;
import java.util.Map;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;

import fr.paris.lutece.plugins.modulenotifygrumappingmanager.business.NotifygruMappingManager;
import fr.paris.lutece.plugins.modulenotifygrumappingmanager.business.NotifygruMappingManagerHome;
import fr.paris.lutece.plugins.modulenotifygrumappingmanager.service.NotifygruMappingManagerService;
import fr.paris.lutece.portal.service.admin.AccessDeniedException;
import fr.paris.lutece.portal.service.message.AdminMessage;
import fr.paris.lutece.portal.service.message.AdminMessageService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import fr.paris.lutece.portal.service.util.AppPathService;
import fr.paris.lutece.portal.util.mvc.admin.MVCAdminJspBean;
import fr.paris.lutece.portal.util.mvc.admin.annotations.Controller;
import fr.paris.lutece.portal.util.mvc.commons.annotations.Action;
import fr.paris.lutece.portal.util.mvc.commons.annotations.View;
import fr.paris.lutece.portal.web.cdi.mvc.Models;
import fr.paris.lutece.portal.web.util.IPager;
import fr.paris.lutece.portal.web.util.Pager;
import fr.paris.lutece.util.ReferenceList;
import fr.paris.lutece.util.url.UrlItem;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import java.util.HashMap;
import java.util.stream.Collectors;

/**
 * This class provides the user interface to manage NotifygruMappingManager features ( manage, create, modify, remove )
 */
@RequestScoped
@Named
@Controller( controllerJsp = "ManageNotifygruMappingManagers.jsp", controllerPath = "jsp/admin/plugins/modulenotifygrumappingmanager/", right = "MODULENOTIFYGRUMAPPINGMANAGER_MANAGEMENT", securityTokenEnabled = true )
public class NotifygruMappingManagerJspBean extends MVCAdminJspBean
{
    private static final Logger LOGGER = LogManager.getLogger( );

    // //////////////////////////////////////////////////////////////////////////
    // Constants

    /**
     * Generated serial ID
     */
    private static final long serialVersionUID = 230502602226206951L;

    // templates
    private static final String TEMPLATE_MANAGE_NOTIFYGRUMAPPINGMANAGERS = "/admin/plugins/modulenotifygrumappingmanager/manage_notifygrumappingmanagers.html";
    private static final String TEMPLATE_CREATE_NOTIFYGRUMAPPINGMANAGER = "/admin/plugins/modulenotifygrumappingmanager/create_notifygrumappingmanager.html";
    private static final String TEMPLATE_MODIFY_NOTIFYGRUMAPPINGMANAGER = "/admin/plugins/modulenotifygrumappingmanager/modify_notifygrumappingmanager.html";

    // Parameters
    private static final String PARAMETER_ID_NOTIFYGRUMAPPINGMANAGER = "id";
    private static final String PARAMS_REQUEST_BEAN_KEY = "beankey";
    private static final String PARAMS_REQUEST_EMAIL = "email";
    private static final String PARAMS_REQUEST_CONNECTION_ID = "connectionid";
    private static final String PARAMS_REQUEST_CUSTOMER_ID = "customerid";
    private static final String PARAMS_REQUEST_MOBILE_PHONE_NUMBER = "mobilephonenumber";
    private static final String PARAMS_REQUEST_FIXED_PHONE_NUMBER = "fixedphonenumber";
    private static final String PARAMS_REQUEST_DEMANDETYPE = "demandetype";
    private static final String PARAMS_REQUEST_DEMAND_REFERENCE = "demandreference";

    // Properties for page titles
    private static final String PROPERTY_PAGE_TITLE_MANAGE_NOTIFYGRUMAPPINGMANAGERS = "modulenotifygrumappingmanager.manage_notifygrumappingmanagers.pageTitle";
    private static final String PROPERTY_PAGE_TITLE_MODIFY_NOTIFYGRUMAPPINGMANAGER = "modulenotifygrumappingmanager.modify_notifygrumappingmanager.pageTitle";
    private static final String PROPERTY_PAGE_TITLE_CREATE_NOTIFYGRUMAPPINGMANAGER = "modulenotifygrumappingmanager.create_notifygrumappingmanager.pageTitle";
    private static final String PROPERTY_DEFAULT_LIST_ITEM_PER_PAGE = "modulenotifygrumappingmanager.listItems.itemsPerPage";

    // Markers
    private static final String MARK_NOTIFYGRUMAPPINGMANAGER_LIST = "notifygrumappingmanager_list";
    private static final String MARK_NOTIFYGRUMAPPINGMANAGER = "notifygrumappingmanager";
    private static final String MARK_NOTIFYGRU_FORM_LIST_PROVIDER = "list_provider";
    private static final String MARK_NOTIFYGRU_FORM_LIST_POSITION = "list_position";
    private static final String MARK_NOTIFYGRU_FORM_CURRENT_BEAN_KEY = "beankey";
    private static final String MARK_BASE_URL = "BASE_URL";
    private static final String MARK_NOTIFYGRU_FORM_MAP_POSITION_LABEL = "mapPositionLabel";

    private static final String JSP_MANAGE_NOTIFYGRUMAPPINGMANAGERS = "jsp/admin/plugins/modulenotifygrumappingmanager/ManageNotifygruMappingManagers.jsp";

    // Properties
    private static final String MESSAGE_CONFIRM_REMOVE_NOTIFYGRUMAPPINGMANAGER = "modulenotifygrumappingmanager.message.confirmRemoveNotifygruMappingManager";

    private static final String VALIDATION_ATTRIBUTES_PREFIX = "modulenotifygrumappingmanager.model.entity.notifygrumappingmanager.attribute.";

    // Views
    private static final String VIEW_MANAGE_NOTIFYGRUMAPPINGMANAGERS = "manageNotifygruMappingManagers";
    private static final String VIEW_CREATE_NOTIFYGRUMAPPINGMANAGER = "createNotifygruMappingManager";
    private static final String VIEW_MODIFY_NOTIFYGRUMAPPINGMANAGER = "modifyNotifygruMappingManager";

    // Actions
    private static final String ACTION_CREATE_NOTIFYGRUMAPPINGMANAGER = "createNotifygruMappingManager";
    private static final String ACTION_MODIFY_NOTIFYGRUMAPPINGMANAGER = "modifyNotifygruMappingManager";
    private static final String ACTION_REMOVE_NOTIFYGRUMAPPINGMANAGER = "removeNotifygruMappingManager";
    private static final String VIEW_CONFIRM_REMOVE_NOTIFYGRUMAPPINGMANAGER = "confirmRemoveNotifygruMappingManager";

    // Infos
    private static final String INFO_NOTIFYGRUMAPPINGMANAGER_CREATED = "modulenotifygrumappingmanager.info.notifygrumappingmanager.created";
    private static final String INFO_NOTIFYGRUMAPPINGMANAGER_UPDATED = "modulenotifygrumappingmanager.info.notifygrumappingmanager.updated";
    private static final String INFO_NOTIFYGRUMAPPINGMANAGER_REMOVED = "modulenotifygrumappingmanager.info.notifygrumappingmanager.removed";
    private static final String ERROR_NOTIFYGRUMAPPINGMANAGER_NOT_FOUND = "modulenotifygrumappingmanager.error.notifygrumappingmanager.notFound";

    private NotifygruMappingManager _notifygrumappingmanager;

    @Inject
    @Pager( listBookmark = MARK_NOTIFYGRUMAPPINGMANAGER_LIST, defaultItemsPerPage = PROPERTY_DEFAULT_LIST_ITEM_PER_PAGE )
    private IPager<NotifygruMappingManager, Void> _pager;

    @Inject 
    private Models model;

    /**
     * Build the Manage View
     * 
     * @param request
     *            The HTTP request
     * @return The page
     */
    @View( value = VIEW_MANAGE_NOTIFYGRUMAPPINGMANAGERS, defaultView = true )
    public String getManageNotifygruMappingManagers( HttpServletRequest request )
    {
        ReferenceList referenceListBean = NotifygruMappingManagerService.getListProvider( getUser( ) );
        // only the mappings of the providers the administrator may see (e.g. workgroup of the appointment form)
        List<NotifygruMappingManager> listNotifygruMappingManagers = NotifygruMappingManagerHome.getNotifygruMappingManagersList( ).stream( )
                .filter( mapping -> NotifygruMappingManagerService.isAuthorized( mapping.getBeanKey( ), getUser( ) ) ).collect( Collectors.toList( ) );
        
        //Fill a map with correspondances between fields position and fields name for all the provider
        Map<String,ReferenceList> mapBeanListPosition = new HashMap<>();
        for ( NotifygruMappingManager notifyGruMappingManager : listNotifygruMappingManagers )
        {
            if ( !referenceListBean.isEmpty( ) )
            {
                mapBeanListPosition.put( notifyGruMappingManager.getBeanKey(), NotifygruMappingManagerService.getMappingPropertiesOfProvider( notifyGruMappingManager.getBeanKey() ) );
            }
        }
        
        UrlItem url = new UrlItem( JSP_MANAGE_NOTIFYGRUMAPPINGMANAGERS );
        String strUrl = url.getUrl( );

        _pager.withBaseUrl( strUrl )
        .withListItem( listNotifygruMappingManagers )
        .populateModels( request, model, getLocale( ) );

        model.put( MARK_NOTIFYGRU_FORM_LIST_PROVIDER, referenceListBean.toMap() );
        model.put( MARK_NOTIFYGRU_FORM_MAP_POSITION_LABEL, mapBeanListPosition );
        return getPage( PROPERTY_PAGE_TITLE_MANAGE_NOTIFYGRUMAPPINGMANAGERS, TEMPLATE_MANAGE_NOTIFYGRUMAPPINGMANAGERS, model );
    }

    /**
     * Returns the form to create a notifygrumappingmanager
     *
     * @param request
     *            The Http request
     * @return the html code of the notifygrumappingmanager form
     */
    @View( VIEW_CREATE_NOTIFYGRUMAPPINGMANAGER )
    public String getCreateNotifygruMappingManager( HttpServletRequest request ) throws AccessDeniedException
    {
        _notifygrumappingmanager = new NotifygruMappingManager( );

        ReferenceList referenceListBean = NotifygruMappingManagerService.getListProvider( getUser( ) );
        String strCurrentBeanKey = request.getParameter( PARAMS_REQUEST_BEAN_KEY );
        if ( strCurrentBeanKey != null )
        {
            checkAuthorized( strCurrentBeanKey );
        }

        model.put( MARK_NOTIFYGRUMAPPINGMANAGER, _notifygrumappingmanager );
        model.put( MARK_NOTIFYGRU_FORM_LIST_PROVIDER, referenceListBean );

        ReferenceList listPosition = new ReferenceList( );

        if ( strCurrentBeanKey != null )
        {
            listPosition = NotifygruMappingManagerService.getMappingPropertiesOfProvider( strCurrentBeanKey );
        }
        else
        {
            if ( !referenceListBean.isEmpty( ) )
            {
                listPosition = NotifygruMappingManagerService.getMappingPropertiesOfProvider( referenceListBean.get( 0 ).getCode( ) );
                strCurrentBeanKey = referenceListBean.get( 0 ).getCode( );
            }
        }

        UrlItem url = new UrlItem( AppPathService.getBaseUrl( request ) );

        model.put( MARK_NOTIFYGRU_FORM_LIST_POSITION, listPosition );
        model.put( MARK_NOTIFYGRU_FORM_CURRENT_BEAN_KEY, strCurrentBeanKey );
        model.put( MARK_BASE_URL, url );

        return getPage( PROPERTY_PAGE_TITLE_CREATE_NOTIFYGRUMAPPINGMANAGER, TEMPLATE_CREATE_NOTIFYGRUMAPPINGMANAGER, model );
    }

    /**
     * Process the data capture form of a new notifygrumappingmanager
     *
     * @param request
     *            The Http Request
     * @return The Jsp URL of the process result
     */
    @Action( ACTION_CREATE_NOTIFYGRUMAPPINGMANAGER )
    public String doCreateNotifygruMappingManager( HttpServletRequest request ) throws AccessDeniedException
    {
        populate( request );
        checkAuthorized( _notifygrumappingmanager.getBeanKey( ) );

        // Check constraints
        if ( !validateBean( _notifygrumappingmanager, VALIDATION_ATTRIBUTES_PREFIX ) )
        {
            return redirectView( request, VIEW_CREATE_NOTIFYGRUMAPPINGMANAGER );
        }

        if ( exitMapping( ) )
        {

            addError( "modulenotifygrumappingmanager.validation.notifygrumappingmanager.BeanKey.exist", getLocale( ) );
            return redirectView( request, VIEW_CREATE_NOTIFYGRUMAPPINGMANAGER );

        }

        NotifygruMappingManagerHome.create( _notifygrumappingmanager );
        addInfo( INFO_NOTIFYGRUMAPPINGMANAGER_CREATED, getLocale( ) );

        return redirectView( request, VIEW_MANAGE_NOTIFYGRUMAPPINGMANAGERS );
    }

    protected void populate( HttpServletRequest request )
    {
        _notifygrumappingmanager = new NotifygruMappingManager( );

        try
        {
            int nId = Integer.parseInt( request.getParameter( PARAMETER_ID_NOTIFYGRUMAPPINGMANAGER ) );
            _notifygrumappingmanager.setId( nId );
        }
        catch( NumberFormatException nfe )
        {
            LOGGER.debug( "No id in the request: the mapping is created" );
        }

        _notifygrumappingmanager.setBeanKey( request.getParameter( PARAMS_REQUEST_BEAN_KEY ) );
        // a position select may be absent (no question offered for the provider): no mapping for that field
        _notifygrumappingmanager.setEmail( position( request, PARAMS_REQUEST_EMAIL ) );
        _notifygrumappingmanager.setConnectionId( position( request, PARAMS_REQUEST_CONNECTION_ID ) );
        _notifygrumappingmanager.setCustomerId( position( request, PARAMS_REQUEST_CUSTOMER_ID ) );
        _notifygrumappingmanager.setMobilePhoneNumber( position( request, PARAMS_REQUEST_MOBILE_PHONE_NUMBER ) );
        _notifygrumappingmanager.setFixedPhoneNumber( position( request, PARAMS_REQUEST_FIXED_PHONE_NUMBER ) );
        _notifygrumappingmanager.setDemandReference( position( request, PARAMS_REQUEST_DEMAND_REFERENCE ) );
        _notifygrumappingmanager.setDemandeTypeId( StringUtils.trimToEmpty( request.getParameter( PARAMS_REQUEST_DEMANDETYPE ) ) );
    }

    /**
     * Reads the position selected for a field of the mapping
     * 
     * @param request
     *            the request
     * @param strParameter
     *            the parameter of the field
     * @return the position, or {@link NotifygruMappingManagerService#MAPPING_POSITION_NONE} when the field is absent or invalid
     */
    private static int position( HttpServletRequest request, String strParameter )
    {
        return NumberUtils.toInt( request.getParameter( strParameter ), NotifygruMappingManagerService.MAPPING_POSITION_NONE );
    }

    /**
     * @return the mapping read by the last populate
     */
    NotifygruMappingManager getPopulatedMapping( )
    {
        return _notifygrumappingmanager;
    }

    private Boolean exitMapping( )
    {
        // not dublicate
        return NotifygruMappingManagerHome.findByPrimaryKey( _notifygrumappingmanager.getBeanKey( ) ) != null;
    }

    /**
     * Manages the removal form of a notifygrumappingmanager whose identifier is in the http request
     *
     * @param request
     *            The Http request
     * @return the html code to confirm
     */
    @View( value = VIEW_CONFIRM_REMOVE_NOTIFYGRUMAPPINGMANAGER, securityTokenAction = ACTION_REMOVE_NOTIFYGRUMAPPINGMANAGER )
    public String getConfirmRemoveNotifygruMappingManager( HttpServletRequest request )
    {
        int nId = Integer.parseInt( request.getParameter( PARAMETER_ID_NOTIFYGRUMAPPINGMANAGER ) );
        UrlItem url = new UrlItem( getActionUrl( ACTION_REMOVE_NOTIFYGRUMAPPINGMANAGER ) );
        url.addParameter( PARAMETER_ID_NOTIFYGRUMAPPINGMANAGER, nId );

        String strMessageUrl = AdminMessageService.getMessageUrl( request, MESSAGE_CONFIRM_REMOVE_NOTIFYGRUMAPPINGMANAGER, null, null, url.getUrl( ),
        		null, AdminMessage.TYPE_CONFIRMATION, null, JSP_MANAGE_NOTIFYGRUMAPPINGMANAGERS );

        return redirect( request, strMessageUrl );
    }

    /**
     * Handles the removal form of a notifygrumappingmanager
     *
     * @param request
     *            The Http request
     * @return the jsp URL to display the form to manage notifygrumappingmanagers
     */
    @Action( ACTION_REMOVE_NOTIFYGRUMAPPINGMANAGER )
    public String doRemoveNotifygruMappingManager( HttpServletRequest request ) throws AccessDeniedException
    {
        int nId = Integer.parseInt( request.getParameter( PARAMETER_ID_NOTIFYGRUMAPPINGMANAGER ) );
        NotifygruMappingManager stored = NotifygruMappingManagerHome.findByPrimaryKey( nId );
        if ( stored != null )
        {
            checkAuthorized( stored.getBeanKey( ) );
        }
        NotifygruMappingManagerHome.remove( nId );
        addInfo( INFO_NOTIFYGRUMAPPINGMANAGER_REMOVED, getLocale( ) );

        return redirectView( request, VIEW_MANAGE_NOTIFYGRUMAPPINGMANAGERS );
    }

    /**
     * Returns the form to update info about a notifygrumappingmanager
     *
     * @param request
     *            The Http request
     * @return The HTML form to update info
     */
    @View( VIEW_MODIFY_NOTIFYGRUMAPPINGMANAGER )
    public String getModifyNotifygruMappingManager( HttpServletRequest request ) throws AccessDeniedException
    {
        int nId = NumberUtils.toInt( request.getParameter( PARAMETER_ID_NOTIFYGRUMAPPINGMANAGER ), -1 );

        _notifygrumappingmanager = NotifygruMappingManagerHome.findByPrimaryKey( nId );

        if ( _notifygrumappingmanager == null )
        {
            // deleted meanwhile (other tab, stale list) or wrong id
            addError( ERROR_NOTIFYGRUMAPPINGMANAGER_NOT_FOUND, getLocale( ) );
            return redirectView( request, VIEW_MANAGE_NOTIFYGRUMAPPINGMANAGERS );
        }

        checkAuthorized( _notifygrumappingmanager.getBeanKey( ) );
        ReferenceList referenceListBean = NotifygruMappingManagerService.getProviderListOfMapping( _notifygrumappingmanager.getBeanKey( ) );
        ReferenceList listPosition = NotifygruMappingManagerService.getMappingPropertiesOfProvider( _notifygrumappingmanager.getBeanKey( ) );

        model.put( MARK_NOTIFYGRUMAPPINGMANAGER, _notifygrumappingmanager );
        model.put( MARK_NOTIFYGRU_FORM_LIST_PROVIDER, referenceListBean );
        model.put( MARK_NOTIFYGRU_FORM_LIST_POSITION, listPosition );

        return getPage( PROPERTY_PAGE_TITLE_MODIFY_NOTIFYGRUMAPPINGMANAGER, TEMPLATE_MODIFY_NOTIFYGRUMAPPINGMANAGER, model );
    }

    /**
     * Process the change form of a notifygrumappingmanager
     *
     * @param request
     *            The Http request
     * @return The Jsp URL of the process result
     */
    @Action( ACTION_MODIFY_NOTIFYGRUMAPPINGMANAGER )
    public String doModifyNotifygruMappingManager( HttpServletRequest request ) throws AccessDeniedException
    {
        populate( request );
        checkAuthorized( _notifygrumappingmanager.getBeanKey( ) );
        NotifygruMappingManager stored = NotifygruMappingManagerHome.findByPrimaryKey( _notifygrumappingmanager.getId( ) );
        if ( stored != null )
        {
            checkAuthorized( stored.getBeanKey( ) );
        }

        // Check constraints
        if ( !validateBean( _notifygrumappingmanager, VALIDATION_ATTRIBUTES_PREFIX ) )
        {
            return redirect( request, VIEW_MODIFY_NOTIFYGRUMAPPINGMANAGER, PARAMETER_ID_NOTIFYGRUMAPPINGMANAGER, _notifygrumappingmanager.getId( ) );
        }

        NotifygruMappingManagerHome.update( _notifygrumappingmanager );
        addInfo( INFO_NOTIFYGRUMAPPINGMANAGER_UPDATED, getLocale( ) );

        return redirectView( request, VIEW_MANAGE_NOTIFYGRUMAPPINGMANAGERS );
    }

    /**
     * Refuses a provider the administrator may not map (e.g. appointment form of another workgroup)
     * 
     * @param strBeanKey
     *            the bean key of the provider
     * @throws AccessDeniedException
     *             when the provider manager refuses it
     */
    private void checkAuthorized( String strBeanKey ) throws AccessDeniedException
    {
        if ( !NotifygruMappingManagerService.isAuthorized( strBeanKey, getUser( ) ) )
        {
            throw new AccessDeniedException( "Provider " + strBeanKey + " not authorized" );
        }
    }
}
