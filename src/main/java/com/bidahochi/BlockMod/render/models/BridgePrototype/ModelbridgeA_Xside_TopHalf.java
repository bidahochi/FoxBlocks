//This File was created with the Minecraft-SMP Modelling Toolbox 2.3.0.0
// Copyright (C) 2026 Minecraft-SMP.de
// This file is for Flan's Flying Mod Version 4.0.x+

// Model: BridgeAXsideTopHalf
// Model Creator: Bida
// Created on: 15.02.2022 - 07:51:13
// Last changed on: 15.02.2022 - 07:51:13

package com.bidahochi.BlockMod.render.models.BridgePrototype; //Path where the model is located

import com.bidahochi.BlockMod.render.tmt.ModelConverter;
import com.bidahochi.BlockMod.render.tmt.ModelRendererTurbo;

public class ModelbridgeA_Xside_TopHalf extends ModelConverter //Same as Filename
{
	int textureX = 256;
	int textureY = 32;

	public ModelbridgeA_Xside_TopHalf() //Same as Filename
	{
		bodyModel = new ModelRendererTurbo[3];

		initbodyModel_1();

		translateAll(0F, 0F, 0F);

		flipAll();
	}

	private void initbodyModel_1()
	{
		bodyModel[0] = new ModelRendererTurbo(this, 1, 8, textureX, textureY); // Box 155
		bodyModel[1] = new ModelRendererTurbo(this, 1, 16, textureX, textureY); // Box 156
		bodyModel[2] = new ModelRendererTurbo(this, 1, 24, textureX, textureY); // Box 157

		bodyModel[0].addBox(0F, -38F, -0.5F, 66, 6, 1, 0F); // Box 155
		bodyModel[0].setRotationPoint(-1F, 74F, 6F);
		bodyModel[0].rotateAngleX = -0.12217305F;

		bodyModel[1].addBox(0F, -6F, 0F, 76, 6, 1, 0F); // Box 156
		bodyModel[1].setRotationPoint(-1F, 42F, 9F);
		bodyModel[1].rotateAngleX = -0.12217305F;
		bodyModel[1].rotateAngleY = 0.06108652F;
		bodyModel[1].rotateAngleZ = 0.43633231F;

		bodyModel[2].addBox(0F, -6F, -0.25F, 76, 6, 1, 0F); // Box 157
		bodyModel[2].setRotationPoint(64F, 42F, 9F);
		bodyModel[2].rotateAngleX = 0.12217305F;
		bodyModel[2].rotateAngleY = 3.07177948F;
		bodyModel[2].rotateAngleZ = 0.43633231F;
	}
}