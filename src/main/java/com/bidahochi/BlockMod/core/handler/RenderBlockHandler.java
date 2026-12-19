package com.bidahochi.BlockMod.core.handler;

import com.bidahochi.BlockMod.blocks.StallParts.*;
import com.bidahochi.BlockMod.blocks.bridgestuff.TileEntitySpecialRenderer.*;
import com.bidahochi.BlockMod.blocks.bridgestuff.tileEntity.*;
import com.bidahochi.BlockMod.blocks.constructionmaterials.roadcover.TileEntitySpecialRenderer.*;
import com.bidahochi.BlockMod.blocks.constructionmaterials.roadcover.TileEntity.*;
import com.bidahochi.BlockMod.blocks.lighting.*;
import com.bidahochi.BlockMod.blocks.lumber.*;
import com.bidahochi.BlockMod.blocks.overhead.*;
import com.bidahochi.BlockMod.blocks.props.*;
import com.bidahochi.BlockMod.blocks.roadpaints.TileEntity.TileRPB;
import com.bidahochi.BlockMod.blocks.roadpaints.TileEntitySpecialRenderer.RoadPaintBlockRenderer;
import com.bidahochi.BlockMod.blocks.streetStuff.*;
import com.bidahochi.BlockMod.render.SimpleBlockRenderingHandlers.BlockRenderMC20w15aWall;
import com.bidahochi.BlockMod.render.SimpleBlockRenderingHandlers.BlockRenderMinecraftFenceWithMetadata;
import com.bidahochi.BlockMod.render.SimpleBlockRenderingHandlers.BlockRenderPatternedPane;
import com.bidahochi.BlockMod.render.SimpleBlockRenderingHandlers.BlockRenderPrivacyPane;
import com.bidahochi.BlockMod.render.SimpleBlockRenderingHandlers.BlockRenderScaffolds;
import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.client.registry.RenderingRegistry;

public class RenderBlockHandler {
    public static int scaffoldRenderId = RenderingRegistry.getNextAvailableRenderId();
    public static int privacyPaneRenderId = RenderingRegistry.getNextAvailableRenderId();
    public static int MC20w15aWall = RenderingRegistry.getNextAvailableRenderId();

    public static int MinecraftFenceAbstractionLayer = RenderingRegistry.getNextAvailableRenderId();

    /** Rendering identifier for patterned panes that require continuous UV mapping. */
    public static final int PATTERNED_PANE_RENDER_ID = RenderingRegistry.getNextAvailableRenderId();

    public static void initializeCustomModels() {
        ClientRegistry.bindTileEntitySpecialRenderer(TileBreakerBox.class, new RenderBreakerBox());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBreakerBox2.class, new RenderBreakerBox2());

        ClientRegistry.bindTileEntitySpecialRenderer(TileClampOnSignDerail.class, new RenderClampOnSignDerail());
        ClientRegistry.bindTileEntitySpecialRenderer(TileClampOnSignStop1.class, new RenderClampOnSignStop1());
        ClientRegistry.bindTileEntitySpecialRenderer(TileClampOnSignStop2.class, new RenderClampOnSignStop2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWaysideWarningSignGreen.class, new RenderWaysideWarningSignGreen());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWaysideWarningSignRed.class, new RenderWaysideWarningSignRed());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWaysideWarningSignYellow.class, new RenderWaysideWarningSignYellow());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWaysideWarningSignYellowRed.class, new RenderWaysideWarningSignYellowRed());

        ClientRegistry.bindTileEntitySpecialRenderer(TileClearanceCone1.class, new RenderClearanceCone1());

        ClientRegistry.bindTileEntitySpecialRenderer(TileCoil_centered.class, new RenderCoil_centered());
        ClientRegistry.bindTileEntitySpecialRenderer(TileCoil_pair.class, new RenderCoil_pair());

        ClientRegistry.bindTileEntitySpecialRenderer(TileToilet.class, new RenderToilet());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWall_sink.class, new RenderWall_sink());

        ClientRegistry.bindTileEntitySpecialRenderer(TileGaggleCam.class, new RenderGaggleCam());

        // Legacy soda tiles inherit the shared configurable-prop renderer.


        ClientRegistry.bindTileEntitySpecialRenderer(TileSign_stop_pole.class, new RenderSign_stop_pole());
        ClientRegistry.bindTileEntitySpecialRenderer(TileSign_stop2_pole.class, new RenderSign_stop2_pole());
        ClientRegistry.bindTileEntitySpecialRenderer(TileSign_stop_allway.class, new RenderSign_stop_allway());
        ClientRegistry.bindTileEntitySpecialRenderer(TileSign_stop2_allway.class, new RenderSign_stop2_allway());

        ClientRegistry.bindTileEntitySpecialRenderer(TileTrafLight_3v_nb.class, new RenderTrafLight_3v_nb());
        ClientRegistry.bindTileEntitySpecialRenderer(TileTrafLight_3v_nb_diag.class, new RenderTrafLight_3v_nb_diag());
        ClientRegistry.bindTileEntitySpecialRenderer(TileTrafLight_3v.class, new RenderTrafLight_3v());
        ClientRegistry.bindTileEntitySpecialRenderer(TileTrafLight_3v_diag.class, new RenderTrafLight_3v_diag());

        ClientRegistry.bindTileEntitySpecialRenderer(TilePole.class, new RenderPole());
        ClientRegistry.bindTileEntitySpecialRenderer(TilePoleDiag.class, new RenderPoleDiag());
        ClientRegistry.bindTileEntitySpecialRenderer(TilePoleTransition.class, new RenderPoleTransition());
        ClientRegistry.bindTileEntitySpecialRenderer(TilePoleTransitionDiag.class, new RenderPoleTransitionDiag());
        ClientRegistry.bindTileEntitySpecialRenderer(TilePoleHorizontal.class, new RenderPoleHorizontal());
        ClientRegistry.bindTileEntitySpecialRenderer(TilePoleHorizontalDiag.class, new RenderPoleHorizontalDiag());

        ClientRegistry.bindTileEntitySpecialRenderer(TileHwyBarrier.class, new RenderHwyBarrier());
        ClientRegistry.bindTileEntitySpecialRenderer(TileHwyBarrier2.class, new RenderHwyBarrier2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileHwyBarrierDiag.class, new RenderHwyBarrierDiag());
        ClientRegistry.bindTileEntitySpecialRenderer(TileHwyBarrier2Diag.class, new RenderHwyBarrier2Diag());
        ClientRegistry.bindTileEntitySpecialRenderer(TileHwyBarrierTransL.class, new RenderHwyBarrierTransL());
        ClientRegistry.bindTileEntitySpecialRenderer(TileHwyBarrierTransR.class, new RenderHwyBarrierTransR());
        ClientRegistry.bindTileEntitySpecialRenderer(TileHwyBarrierTransL2.class, new RenderHwyBarrierTransL2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileHwyBarrierTransR2.class, new RenderHwyBarrierTransR2());


        ClientRegistry.bindTileEntitySpecialRenderer(TileNeonCageLampRoof.class, new RenderNeonCageLampRoof());
        ClientRegistry.bindTileEntitySpecialRenderer(TileNeonCageLampWallV.class, new RenderNeonCageLampWallV());
        ClientRegistry.bindTileEntitySpecialRenderer(TileNeonCageLampWallH.class, new RenderNeonCageLampWallH());
        ClientRegistry.bindTileEntitySpecialRenderer(TileExteriorLightSquare.class, new RenderExteriorLightSquare());
        ClientRegistry.bindTileEntitySpecialRenderer(TileExteriorLightSquare2.class, new RenderExteriorLightSquare2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileLamp2warm.class, new RenderLamp2warm());
        ClientRegistry.bindTileEntitySpecialRenderer(TileLamp2cold.class, new RenderLamp2cold());

        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_Center.class, new RenderBridgeA_Center());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_CenterDiag.class, new RenderBridgeA_CenterDiag());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_X_Side_Center_Top.class, new RenderBridgeA_X_Side_Top());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_X_Side_Center_TopHalf.class, new RenderBridgeA_X_Side_TopHalf());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_X_Side_Center_TopDiag.class, new RenderBridgeA_X_Side_TopDiag());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_X_Side_Center_TopDiagHalf.class, new RenderBridgeA_X_Side_TopDiagHalf());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_X_Side_Center_Bottom.class, new RenderBridgeA_X_Side_Bottom());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_X_Side_Center_BottomDiag.class, new RenderBridgeA_X_Side_BottomDiag());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_X_Side_Center_Top5x.class, new RenderBridgeA_X_Side_Top5x());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_X_Side_Center_Bottom5x.class, new RenderBridgeA_X_Side_Bottom5x());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_Side_Top.class, new RenderBridgeA_Side_Top());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_Side_TopDiag.class, new RenderBridgeA_Side_TopDiag());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_Side_Bottom.class, new RenderBridgeA_Side_Bottom());
        ClientRegistry.bindTileEntitySpecialRenderer(TileBridgeA_Side_BottomDiag.class, new RenderBridgeA_Side_BottomDiag());

        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCoverDynamic1X1.class, new RenderDynamicRoadCover1X1());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCoverDynamic1X2.class, new RenderDynamicRoadCover1X2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCoverDynamic1X3.class, new RenderDynamicRoadCover1X3());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCover0.class, new RenderRoadCover0());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCover1.class, new RenderRoadCover1());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCover2.class, new RenderRoadCover2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCover3.class, new RenderRoadCover3());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCover4.class, new RenderRoadCover4());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCover5.class, new RenderRoadCover5());
        ClientRegistry.bindTileEntitySpecialRenderer(TileRoadCover6.class, new RenderRoadCover6());

        ClientRegistry.bindTileEntitySpecialRenderer(TileWrappedWood1.class, new RenderWrappedWood1());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWrappedWood2.class, new RenderWrappedWood2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWrappedWood3.class, new RenderWrappedWood3());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWrappedWood4.class, new RenderWrappedWood4());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWrappedWood5.class, new RenderWrappedWood5());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWrappedWood6.class, new RenderWrappedWood6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileWrappedWood7.class, new RenderWrappedWood7());

        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood1.class, new RenderUnWrappedWood1());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood2.class, new RenderUnWrappedWood2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood3.class, new RenderUnWrappedWood3());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood4.class, new RenderUnWrappedWood4());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood5.class, new RenderUnWrappedWood5());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood6.class, new RenderUnWrappedWood6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood7.class, new RenderUnWrappedWood7());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood8.class, new RenderUnWrappedWood8());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood9.class, new RenderUnWrappedWood9());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood10.class, new RenderUnWrappedWood10());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood11.class, new RenderUnWrappedWood11());
        ClientRegistry.bindTileEntitySpecialRenderer(TileUnWrappedWood12.class, new RenderUnWrappedWood12());

        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_curve_3.class, new RenderOverhead_pole_curve_3());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_curve_3alt.class, new RenderOverhead_pole_curve_3alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_curve_5.class, new RenderOverhead_pole_curve_5());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_curve_5alt.class, new RenderOverhead_pole_curve_5alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_curve_10.class, new RenderOverhead_pole_curve_10());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_curve_10alt.class, new RenderOverhead_pole_curve_10alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_curve_16.class, new RenderOverhead_pole_curve_16());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_curve_16alt.class, new RenderOverhead_pole_curve_16alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_scurve_8.class, new RenderOverhead_pole_scurve_8());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_scurve_8alt.class, new RenderOverhead_pole_scurve_8alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_scurve_12.class, new RenderOverhead_pole_scurve_12());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_scurve_12alt.class, new RenderOverhead_pole_scurve_12alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_scurve_16.class, new RenderOverhead_pole_scurve_16());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_scurve_16alt.class, new RenderOverhead_pole_scurve_16alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_slope_6.class, new RenderOverhead_pole_slope_6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_slope_6alt.class, new RenderOverhead_pole_slope_6alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_slope_12.class, new RenderOverhead_pole_slope_12());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_slope_12alt.class, new RenderOverhead_pole_slope_12alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_slope_18.class, new RenderOverhead_pole_slope_18());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_slope_18alt.class, new RenderOverhead_pole_slope_18alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_straight_6.class, new RenderOverhead_pole_straight_6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_switch_6.class, new RenderOverhead_pole_switch_6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_switch_6alt.class, new RenderOverhead_pole_switch_6alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_switch_parallel.class, new RenderOverhead_pole_switch_parallel());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_switch_parallelalt.class, new RenderOverhead_pole_switch_parallelalt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole.class, new RenderOverhead_pole());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_pole_end.class, new RenderOverhead_pole_end());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_end.class, new RenderOverhead_hanger_end());

        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_curve_3.class, new RenderOverhead_hanger_curve_3());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_curve_5.class, new RenderOverhead_hanger_curve_5());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_curve_10.class, new RenderOverhead_hanger_curve_10());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_curve_16.class, new RenderOverhead_hanger_curve_16());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_scurve_8.class, new RenderOverhead_hanger_scurve_8());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_scurve_8alt.class, new RenderOverhead_hanger_scurve_8alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_scurve_12.class, new RenderOverhead_hanger_scurve_12());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_scurve_12alt.class, new RenderOverhead_hanger_scurve_12alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_scurve_16.class, new RenderOverhead_hanger_scurve_16());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_scurve_16alt.class, new RenderOverhead_hanger_scurve_16alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_slope_6.class, new RenderOverhead_hanger_slope_6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_slope_12.class, new RenderOverhead_hanger_slope_12());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_slope_18.class, new RenderOverhead_hanger_slope_18());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_straight_6.class, new RenderOverhead_hanger_straight_6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_switch_6.class, new RenderOverhead_hanger_switch_6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_switch_6alt.class, new RenderOverhead_hanger_switch_6alt());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_switch_parallel.class, new RenderOverhead_hanger_switch_parallel());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_hanger_switch_parallelalt.class, new RenderOverhead_hanger_switch_parallelalt());

        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_npole_straight_1.class, new RenderOverhead_npole_straight_1());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_npole_straight_3.class, new RenderOverhead_npole_straight_3());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_npole_straight_6.class, new RenderOverhead_npole_straight_6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_npole_slope_6.class, new RenderOverhead_npole_slope_6());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_npole_slope_12.class, new RenderOverhead_npole_slope_12());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_npole_slope_18.class, new RenderOverhead_npole_slope_18());
        ClientRegistry.bindTileEntitySpecialRenderer(TileOverhead_npole_x.class, new RenderOverhead_npole_x());

        ClientRegistry.bindTileEntitySpecialRenderer(TileStallPart_T.class, new RenderStallPart_T());
        ClientRegistry.bindTileEntitySpecialRenderer(TileStallPart_Straight.class, new RenderStallPart_Straight());
        ClientRegistry.bindTileEntitySpecialRenderer(TileStallPart_Edge1.class, new RenderStallPart_Edge1());
        ClientRegistry.bindTileEntitySpecialRenderer(TileStallPart_Edge2.class, new RenderStallPart_Edge2());
        ClientRegistry.bindTileEntitySpecialRenderer(TileStallPart_TB.class, new RenderStallPart_TB());
        ClientRegistry.bindTileEntitySpecialRenderer(TileStallPart_StraightB.class, new RenderStallPart_StraightB());
        ClientRegistry.bindTileEntitySpecialRenderer(TileStallPart_Edge1B.class, new RenderStallPart_Edge1B());
        ClientRegistry.bindTileEntitySpecialRenderer(TileStallPart_Edge2B.class, new RenderStallPart_Edge2B());

        ClientRegistry.bindTileEntitySpecialRenderer(TileRPB.class, new RoadPaintBlockRenderer());

        ClientRegistry.bindTileEntitySpecialRenderer(TileXmasLights1_top_white.class, new RenderXmasLights1_top_white());
        ClientRegistry.bindTileEntitySpecialRenderer(TileXmasLights1_bottom_white.class, new RenderXmasLights1_bottom_white());
        ClientRegistry.bindTileEntitySpecialRenderer(TileXmasLights1_top_rainbow.class, new RenderXmasLights1_top_rainbow());
        ClientRegistry.bindTileEntitySpecialRenderer(TileXmasLights1_bottom_rainbow.class, new RenderXmasLights1_bottom_rainbow());

        // The alternate legacy dryvan block retains its dedicated renderer.
        ClientRegistry.bindTileEntitySpecialRenderer(TilePropTrailerDryvan1a.class, new RenderPropTrailerDryvan1a());

        RenderingRegistry.registerBlockHandler(scaffoldRenderId, new BlockRenderScaffolds(scaffoldRenderId));
        RenderingRegistry.registerBlockHandler(privacyPaneRenderId, new BlockRenderPrivacyPane(privacyPaneRenderId));
        RenderingRegistry.registerBlockHandler(
                PATTERNED_PANE_RENDER_ID,
                new BlockRenderPatternedPane(PATTERNED_PANE_RENDER_ID)
        );
        RenderingRegistry.registerBlockHandler(MC20w15aWall, new BlockRenderMC20w15aWall(MC20w15aWall));
        RenderingRegistry.registerBlockHandler(MinecraftFenceAbstractionLayer, new BlockRenderMinecraftFenceWithMetadata(MinecraftFenceAbstractionLayer));

    }
}
